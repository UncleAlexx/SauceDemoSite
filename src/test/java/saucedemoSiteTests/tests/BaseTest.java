package saucedemoSiteTests.tests;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import saucedemoSiteTests.constants.TimeConstants;
import saucedemoSiteTests.pages.*;
import saucedemoSiteTests.services.DriverHolder;
import saucedemoSiteTests.services.TestFixture;
import saucedemoSiteTests.views.User;

import java.util.List;
import java.util.Random;
import java.util.function.Function;

public abstract class BaseTest{
    public static final List<User> VALID_USERS =
            List.of(new User("standard_user", "secret_sauce", "firstname", "lastname", "555555"));

    public static Random RANDOM_GEN = new Random();

    private static final String BASE_URL = "https://www.saucedemo.com/";
    private static final String WEB_SOCKET_URL_DRIVER_OPTION_NAME = "webSocketUrl";
    protected static Function<Integer, Integer> RANDOM_INVENTORY_GOODS_BUTTON_CLICKER;

    protected static Function<Integer, String> RANDOM_CART_GOODS_BUTTON_CLICKER;
    private static EdgeOptions options;

    protected static LoginPage loginPage;
    protected static InventoryPage inventoryPage;
    protected static CartPage cartPage;
    protected static CheckoutStepOnePage checkoutStepOnePage;
    protected static CheckoutStepTwoPage checkoutStepTwoPage;
    protected static CheckoutCompletePage checkoutCompletePage;

    @BeforeClass
    public void beforeAll(){
        options = new EdgeOptions();
        options.setCapability(WEB_SOCKET_URL_DRIVER_OPTION_NAME, true);
        TestFixture.setCurrentExistingUsers(VALID_USERS);
        checkoutCompletePage = new CheckoutCompletePage();
        cartPage = new CartPage();
        loginPage = new LoginPage();
        inventoryPage = new InventoryPage();
        checkoutStepOnePage = new CheckoutStepOnePage();
        checkoutStepTwoPage = new CheckoutStepTwoPage();
        RANDOM_INVENTORY_GOODS_BUTTON_CLICKER = inventoryPage::clickOnNestedInGoodButtonByIndex;
        RANDOM_CART_GOODS_BUTTON_CLICKER = cartPage::clickOnButton;
    }

    @BeforeMethod(alwaysRun = true)
    public void startUp(){
        DriverHolder.set(new EdgeDriver(options));

        DriverHolder.get().manage().window().maximize();
        DriverHolder.get().navigate().to(BASE_URL);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        DriverHolder.get().quit();
    }

    protected void loginSuccessfully(){
        User validUser = TestFixture.validUser();
        loginPage.login(validUser.login(), validUser.password());
        DriverHolder.get().manage().timeouts().implicitlyWait(TimeConstants.DEFAULT_TIMEOUT);
    }

    protected void addRandomGoodsInInventorySignedIn(){
        loginSuccessfully();
        var clickCount = RANDOM_GEN.nextInt(1, inventoryPage.getNestedInGoodButtonsCount());
        for (int i = 0; i < clickCount;i++){
            inventoryPage.clickOnNestedInGoodButtonByIndex(i);
        }
    }

    protected <T> T clickOnRandomGoodButton(Function<Integer, T> clickable){
        return clickable.apply(RANDOM_GEN.nextInt(0, inventoryPage.getNestedInGoodButtonsCount()));
    }
}
