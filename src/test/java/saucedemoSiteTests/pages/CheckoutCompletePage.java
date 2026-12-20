package saucedemoSiteTests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage{
    private static final By CHECKOUT_COMPLETE_PAGE_UNIQUE_ELEMENT_LOCATOR =
            By.cssSelector("[data-test='Checkout: Complete!']");

    private static final String PATH_NAME = CheckoutCompletePage.class.getSimpleName().replace("Page","").
            replaceAll("(.)([A-Z])","$1-$2").toLowerCase() + DOT_HTML_RAW;

    public CheckoutCompletePage() {
        super(CHECKOUT_COMPLETE_PAGE_UNIQUE_ELEMENT_LOCATOR, PATH_NAME);
    }
}
