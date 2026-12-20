package saucedemoSiteTests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import saucedemoSiteTests.constants.TimeConstants;
import saucedemoSiteTests.services.DriverHolder;

import java.util.List;

public class CartPage extends BasePage{
    private static final By TO_CHECKOUT_STEP_ONE_PAGE_BUTTON_LOCATOR = By.id("checkout");
    private static final By TO_INVENTORY_PAGE_BUTTON_LOCATOR = By.id("continue-shopping");
    private static final By CART_BADGE_COUNTER_LOCATOR = By.cssSelector("[class = 'shopping_cart_badge']");
    private static final By GOODS_NAMES_LOCATOR = By.cssSelector("[data-test='inventory-item-name']");
    private static final By GOODS_PRICES_LOCATOR = By.cssSelector("[data-test='inventory-item-price']");
    private static final By UNIQUE_CART_ELEMENT_LOCATOR =
            By.xpath("//*[@data-test='title' and text() = 'Your Cart']");
    private static final By REMOVE_BUTTONS_LOCATOR = By.xpath("(//*[contains(@class, ' cart_button')])");
    private static final By FROM_REMOVE_BUTTON_TO_GOOD_ID_PATH = By.xpath("../preceding-sibling::a");

    private static final String PATH_NAME = CartPage.class.getSimpleName().
            replace("Page","").toLowerCase() + DOT_HTML_RAW;
    private static final String ID_ATTRIBUTE_RAW = "id";

    private static final int DEFAULT_BADGE_COUNTER_VALUE = 0;

    public CartPage() {
        super(UNIQUE_CART_ELEMENT_LOCATOR, PATH_NAME);
    }

    public String[] getGoodsIds(){
        return permuteBy(REMOVE_BUTTONS_LOCATOR, e -> e.getAttribute(ID_ATTRIBUTE_RAW), String[]::new);
    }

    public Double[] goodsPrices(){
        return permuteBy(GOODS_PRICES_LOCATOR, e ->Double.parseDouble(e.getText().substring(1)),
                Double[]::new);
    }

    public String[] goodsNames(){
        return permuteBy(GOODS_NAMES_LOCATOR, WebElement::getText, String[]::new);
    }

    public int getCartBadgeCounter(){
        List<WebElement> elements = DriverHolder.get().findElements(CART_BADGE_COUNTER_LOCATOR);
        return elements.isEmpty()? DEFAULT_BADGE_COUNTER_VALUE : Integer.parseInt(elements.getFirst().getText());
    }

    public String clickOnButton(int index){
        WebElement buttonToClick = getNestedInGoodButtonByIndex(index);
        String buttonId = buttonToClick.findElement(FROM_REMOVE_BUTTON_TO_GOOD_ID_PATH).getAttribute(ID_ATTRIBUTE_RAW);
        buttonToClick.click();
        DriverHolder.get().manage().timeouts().implicitlyWait(TimeConstants.DEFAULT_TIMEOUT);
        return buttonId;
    }

    public void redirectToInventoryPage(){
        redirectToPage(DriverHolder.get().findElement(TO_INVENTORY_PAGE_BUTTON_LOCATOR)::click);
    }

    public void redirectToCheckoutStepOnePage(){
        redirectToPage(DriverHolder.get().findElement(TO_CHECKOUT_STEP_ONE_PAGE_BUTTON_LOCATOR)::click);
    }
}
