package saucedemoSiteTests.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import saucedemoSiteTests.constants.TimeConstants;
import saucedemoSiteTests.services.DriverHolder;

import java.util.Objects;
import java.util.function.Function;
import java.util.function.IntFunction;

public abstract class BasePage {
    protected static final String DOT_HTML_RAW = ".html";

    private final static String BUTTONS_NESTED_IN_GOODS_LOCATOR_TEXT = "(//*[text()='Remove' or text() = 'Add to cart'])";
    private final static By BUTTONS_NESTED_IN_GOODS_LOCATOR  = By.xpath(BUTTONS_NESTED_IN_GOODS_LOCATOR_TEXT);

    public final String pathName;

    protected final By uniquePageElementLocator;

    public BasePage(By uniquePageElementLocator, String name) {
        this.pathName = name;
        this.uniquePageElementLocator = uniquePageElementLocator;
    }

    public int getNestedInGoodButtonsCount(){
        return DriverHolder.get().findElements(BUTTONS_NESTED_IN_GOODS_LOCATOR).size();
    }

    public boolean isDisplayed(){
       var uniquePageElements = DriverHolder.get().findElements(uniquePageElementLocator);
       return !uniquePageElements.isEmpty() && uniquePageElements.getFirst().isDisplayed();
    }

    public boolean isOpen(){
        return Objects.requireNonNull(DriverHolder.get().getCurrentUrl()).endsWith(pathName) || pathName.equals("/");
    }

    protected void redirectToPage(Runnable gotoNewPageCallback){
        gotoNewPageCallback.run();
        DriverHolder.get().manage().timeouts().implicitlyWait(TimeConstants.DEFAULT_TIMEOUT);
    }

    protected WebElement getNestedInGoodButtonByIndex(int index){
        if(index >= 0){
            return DriverHolder.get().findElement(By.xpath(String.format("%s[%d]", BUTTONS_NESTED_IN_GOODS_LOCATOR_TEXT, index + 1)));
        }
        return null;
    }

    protected <T> T[] permuteBy(By locator, Function<WebElement, T> permFunction, IntFunction<T[]> arrayGenerator){
        return DriverHolder.get().findElements(locator).stream().map(permFunction).toArray(arrayGenerator);
    }
}
