package saucedemoSiteTests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import saucedemoSiteTests.constants.TimeConstants;
import saucedemoSiteTests.services.DriverHolder;

import java.util.List;

public class LoginPage extends BasePage{
    private static final By USER_NAME_TEXTBOX_LOCATOR = By.id("user-name");
    private static final By PASSWORD_TEXTBOX_LOCATOR = By.id("password");
    private static final By LOGIN_BUTTON_LOCATOR = By.id("login-button");
    private static final By LOGIN_ERROR_DISPLAY_LOCATOR = By.cssSelector("[data-test='error']");
    private static final By LOGIN_UNIQUE_ELEMENT_LOCATOR = By.id("login_credentials");
    private static final String PATH_NAME = "/";

    public LoginPage() {
        super(LOGIN_UNIQUE_ELEMENT_LOCATOR , PATH_NAME);
    }

    public String getCurrentErrorText(){
        var errorAsList = getLoginErrorAsList();
        return errorAsList.isEmpty()? "" : errorAsList.getFirst().getText();
    }

    public boolean isErrorDisplayed(){
        var errorAsList = getLoginErrorAsList();
        return !errorAsList.isEmpty() && errorAsList.getFirst().isDisplayed();
    }

    public void login(String login, String password){
        DriverHolder.get().manage().timeouts().implicitlyWait(TimeConstants.DEFAULT_TIMEOUT);
        DriverHolder.get().findElement(USER_NAME_TEXTBOX_LOCATOR).sendKeys(login);
        DriverHolder.get().findElement(PASSWORD_TEXTBOX_LOCATOR).sendKeys(password);
        DriverHolder.get().findElement(LOGIN_BUTTON_LOCATOR).click();
        DriverHolder.get().manage().timeouts().implicitlyWait(TimeConstants.DEFAULT_TIMEOUT);
    }

    private List<WebElement> getLoginErrorAsList(){
        return DriverHolder.get().findElements(LOGIN_ERROR_DISPLAY_LOCATOR);
    }
}
