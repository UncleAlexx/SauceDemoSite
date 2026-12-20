package saucedemoSiteTests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import saucedemoSiteTests.services.DriverHolder;

public class CheckoutStepTwoPage extends BasePage{
    private static final By TOTAL_GOODS_PRICE_LOCATOR = By.xpath("//*[@data-test='subtotal-label']");
    private static final By ALL_BOUGHT_GOODS_LOCATOR = By.xpath("//*[@data-test='inventory-item-name']");
    private static final By CHECKOUT_STEP_TWO_PAGE_UNIQUE_ELEMENT_LOCATOR =
        By.xpath("//*[@data-test='title' and text() = 'Checkout: Overview']");
    private static final By TO_INVENTORY_PAGE_LOCATOR = By.xpath("//*[@id='cancel']");

    private static final By TO_CHECKOUT_COMPLETE_LOCATOR = By.xpath("//*[@id='finish']");

    private static final String PATH_NAME = CheckoutStepTwoPage.class.getSimpleName().replace("Page","").
            replaceAll("(.)([A-Z])","$1-$2").toLowerCase() + DOT_HTML_RAW;
    private static final String ALL_BEFORE_DOLLAR_SIGN_WITH_DOLLAR_SIGN_REGEX = "^.*\\$";

    public CheckoutStepTwoPage() {
        super(CHECKOUT_STEP_TWO_PAGE_UNIQUE_ELEMENT_LOCATOR, PATH_NAME);
    }

    public double displayedTotalPrice(){
         return Double.parseDouble(DriverHolder.get().findElement(TOTAL_GOODS_PRICE_LOCATOR).getText().
                 replaceFirst(ALL_BEFORE_DOLLAR_SIGN_WITH_DOLLAR_SIGN_REGEX, ""));
    }

    public void redirectToInventoryPage(){
        redirectToPage(DriverHolder.get().findElement(TO_INVENTORY_PAGE_LOCATOR)::click);
    }

    public void redirectToCheckoutCompletePage(){
        redirectToPage(DriverHolder.get().findElement(TO_CHECKOUT_COMPLETE_LOCATOR)::click);
    }

    public String[] boughtGoodsNames(){
        return permuteBy(ALL_BOUGHT_GOODS_LOCATOR, WebElement::getText, String[]::new);
    }
}
