package saucedemoSiteTests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import saucedemoSiteTests.constants.TimeConstants;
import saucedemoSiteTests.enums.InventoryFilter;
import saucedemoSiteTests.services.DriverHolder;

import java.util.Optional;

public class InventoryPage extends BasePage{
    private final static By GOODS_PRICES_LOCATOR = By.cssSelector("[data-test='inventory-item-price']");
    private final static By GOODS_NAMES_LOCATOR = By.cssSelector("[data-test='inventory-item-name']");
    private final static By INVENTORY_UNIQUE_ELEMENT_LOCATOR =
            By.xpath("//*[@data-test='title' and text() = 'Products']");
    private final static By TO_CART_PAGE_BUTTON_LOCATOR = By.xpath("//*[@data-test='shopping-cart-link']");
    private final static By ADDED_TO_CART_GOODS_NAMES_LOCATOR =
            By.xpath("//*[text()='Remove']/preceding::*[@data-test='inventory-item-name']");

    private final static String PATH_NAME = InventoryPage.class.getSimpleName().
            replace("Page","").toLowerCase() + DOT_HTML_RAW;

    public InventoryPage() {
        super(INVENTORY_UNIQUE_ELEMENT_LOCATOR, PATH_NAME);
    }

    public int clickOnNestedInGoodButtonByIndex(int index){
        WebElement goodButtonByIndex = getNestedInGoodButtonByIndex(index);
        if (goodButtonByIndex != null){
            goodButtonByIndex.click();
        }
        DriverHolder.get().manage().timeouts().implicitlyWait(TimeConstants.DEFAULT_TIMEOUT);
        return index;
    }

    public void applyFilter(InventoryFilter filter){
        DriverHolder.get().findElement(filter.locator).click();
        DriverHolder.get().manage().timeouts().implicitlyWait(TimeConstants.DEFAULT_TIMEOUT);
    }

    public String getNestedInGoodButtonTextByIndex(int index){
        return Optional.ofNullable(getNestedInGoodButtonByIndex(index)).map(WebElement::getText).orElse("");
    }

    public String[] addedToCartGoodsNames(){
        return permuteBy(ADDED_TO_CART_GOODS_NAMES_LOCATOR, WebElement::getText, String[]::new);
    }

    public String[] getGoodsNames(){
        return permuteBy(GOODS_NAMES_LOCATOR, WebElement::getText, String[]::new);
    }

    public Double[] getGoodsPrices() {
        return permuteBy(GOODS_PRICES_LOCATOR, e ->Double.valueOf(e.getText().substring(1)),
                Double[]::new);
    }

    public void redirectToLoginPage(){
        redirectToPage(DriverHolder.get().navigate()::back);
    }

    public void refresh(){
        redirectToPage(DriverHolder.get().navigate()::refresh);
    }

    public void redirectToCartPage(){
        redirectToPage(DriverHolder.get().findElement(TO_CART_PAGE_BUTTON_LOCATOR)::click);
        DriverHolder.get().manage().timeouts().implicitlyWait(TimeConstants.DEFAULT_TIMEOUT);
    }
}
