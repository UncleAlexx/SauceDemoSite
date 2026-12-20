package saucedemoSiteTests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import saucedemoSiteTests.constants.TimeConstants;
import saucedemoSiteTests.services.DriverHolder;

import java.util.List;

public class CheckoutStepOnePage extends BasePage{
    private final static By FIRST_NAME_TEXTBOX_LOCATOR = By.id("first-name");
    private final static By LAST_NAME_TEXTBOX_LOCATOR = By.id("last-name");
    private final static By POSTAL_CODE_TEXTBOX_LOCATOR = By.id("postal-code");
    private final static By TO_CHECKOUT_STEP_TWO_PAGE_BUTTON_LOCATOR = By.id("continue");
    private final static By TO_CART_PAGE_BUTTON_LOCATOR = By.id("cancel");
    private static final By CHECKOUT_STEP_ONE_PAGE_UNIQUE_ELEMENT_LOCATOR =
        By.xpath("//*[@data-test='title' and text() = 'Checkout: Your Information']");
    private static final By LOGIN_ERROR_CONTAINER_LOCATOR = By.cssSelector("[data-test='error']");

    private static final String PATH_NAME = CheckoutStepOnePage.class.getSimpleName().replace("Page","").
            replaceAll("(.)([A-Z])","$1-$2").toLowerCase() + DOT_HTML_RAW;

    public CheckoutStepOnePage() {
        super(CHECKOUT_STEP_ONE_PAGE_UNIQUE_ELEMENT_LOCATOR, PATH_NAME);
    }

    public void redirectToCart(){
        redirectToPage(DriverHolder.get().findElement(TO_CART_PAGE_BUTTON_LOCATOR)::click);
    }

    public String getCurrentErrorText(){
        var errorAsList = loginErrorContainerAsList();
        return errorAsList.isEmpty()? "" : errorAsList.getFirst().getText();
    }

    public boolean isErrorDisplayed(){
        var errorAsList = loginErrorContainerAsList();
        return !errorAsList.isEmpty() && errorAsList.getFirst().isDisplayed();
    }

    public void toCheckoutStepTwoPage(String firstName, String lastName, String postalCode){
        DriverHolder.get().findElement(FIRST_NAME_TEXTBOX_LOCATOR).sendKeys(firstName);
        DriverHolder.get().findElement(LAST_NAME_TEXTBOX_LOCATOR).sendKeys(lastName);
        DriverHolder.get().findElement(POSTAL_CODE_TEXTBOX_LOCATOR).sendKeys(postalCode);
        DriverHolder.get().findElement(TO_CHECKOUT_STEP_TWO_PAGE_BUTTON_LOCATOR).click();
        DriverHolder.get().manage().timeouts().implicitlyWait(TimeConstants.DEFAULT_TIMEOUT);
    }

    private List<WebElement> loginErrorContainerAsList(){
        return DriverHolder.get().findElements(LOGIN_ERROR_CONTAINER_LOCATOR);
    }
}
