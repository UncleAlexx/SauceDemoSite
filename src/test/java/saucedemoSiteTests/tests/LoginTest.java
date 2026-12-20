package saucedemoSiteTests.tests;

import java.util.concurrent.*;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import saucedemoSiteTests.constants.TimeConstants;
import saucedemoSiteTests.services.CookiesExtractor;
import saucedemoSiteTests.services.DriverHolder;
import saucedemoSiteTests.views.User;
import saucedemoSiteTests.enums.LoginErrors;
import saucedemoSiteTests.services.TestFixture;

@Test
public class LoginTest extends BaseTest {
    private static final String AUTH_COOKIE_NAME = "session-username";
    private static final User LOCKOUT_USER = new User("locked_out_user", "secret_sauce");
    private static final CookiesExtractor cookiesExtractor = new CookiesExtractor(AUTH_COOKIE_NAME);

    private final Object lock = new Object();
    private final CountDownLatch LATCH = new CountDownLatch(1);

    public void loginButtonClick_ShouldRedirectToInventory_WhenCredentialsMatch() {
        loginSuccessfully();
        Assert.assertTrue(inventoryPage.isOpen());
    }

    public void loginButtonClick_ShouldDisplayInventory_WhenCredentialsMatch() {
        loginSuccessfully();
        Assert.assertTrue(inventoryPage.isDisplayed());
    }

    public void loginButtonClick_ShouldCreateCookie_WhenCredentialsMatch() {
        loginSuccessfully();
        Assert.assertNotEquals(cookiesExtractor.getCookie(), null);
    }

    public void refreshButtonClick_ShouldPersistCookie_WhenClickedOnInventory() {
        loginSuccessfully();
        inventoryPage.refresh();

        Assert.assertNotEquals(cookiesExtractor.getCookie(), null);
    }
    public void refreshButtonClick_ShouldDisplayInventory_WhenClickedOnInventory() {
        loginSuccessfully();
        inventoryPage.refresh();

        Assert.assertTrue(inventoryPage.isDisplayed());
    }

    public void refreshButton_ShouldPersistCookie_WhenClickedOnInventory() {
        WebDriver driver = DriverHolder.get();
        loginSuccessfully();
        try (ExecutorService pool = Executors.newSingleThreadExecutor()) {
            pool.submit(() -> {
                try {
                    synchronized (lock) {
                        LATCH.await();
                    }
                } catch (InterruptedException e) {
                    Assert.fail();
                }
                synchronized (lock) {
                    driver.navigate().refresh();
                    driver.manage().timeouts().implicitlyWait(TimeConstants.DEFAULT_TIMEOUT);
                }
            });

            Assert.assertEquals(cookiesExtractor.getCookieValueInHeader(driver, LATCH, inventoryPage.pathName), AUTH_COOKIE_NAME);
        }
    }

    public void loginButtonClick_ShouldDisplayError_WhenUserDoesntExist() {
        loginPage.login(TestFixture.invalidUser().login(), TestFixture.invalidUser().password());
        Assert.assertTrue(loginPage.isErrorDisplayed());
    }

    public void errorText_ShouldShowInvalidCredentialsMessage_WhenUserDoesNotExist() {
        loginPage.login(TestFixture.invalidUser().login(), TestFixture.invalidUser().password());
        Assert.assertEquals(loginPage.getCurrentErrorText(), LoginErrors.INVALID_CREDENTIALS.message);
    }

    public void loginButtonClick_ShouldDisplayError_WhenPasswordInvalid() {
        loginPage.login(TestFixture.validUser().login(), TestFixture.invalidUser().password());
        Assert.assertEquals(loginPage.getCurrentErrorText(), LoginErrors.INVALID_CREDENTIALS.message);
    }

    public void errorText_ShouldShowInvalidCredentialsMessage_WhenPasswordInvalid() {
        loginPage.login(TestFixture.validUser().login(), TestFixture.invalidUser().password());
        Assert.assertEquals(loginPage.getCurrentErrorText(), LoginErrors.INVALID_CREDENTIALS.message);
    }

    public void loginButtonClick_ShouldDisplayError_WhenUserLockedOut() {
        loginPage.login(LOCKOUT_USER.login(), LOCKOUT_USER.password());
        Assert.assertTrue(loginPage.isErrorDisplayed());
    }

    public void errorText_ShouldShowUserLocketOutMessage_WhenUserLockedOut() {
        loginPage.login(LOCKOUT_USER.login(), LOCKOUT_USER.password());
        Assert.assertEquals(loginPage.getCurrentErrorText(), LoginErrors.USER_LOCKET_OUT.message);
    }
}