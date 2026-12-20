package saucedemoSiteTests.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import saucedemoSiteTests.enums.UserDataErrors;
import saucedemoSiteTests.services.InvalidUser;
import saucedemoSiteTests.services.TestFixture;
import saucedemoSiteTests.views.User;

@Test
public class CheckoutStepOneTest extends BaseTest {

    public void cancelButton_ShouldDisplayCart_WhenClicked(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();
        cartPage.redirectToCheckoutStepOnePage();

        checkoutStepOnePage.redirectToCart();
        Assert.assertTrue(cartPage.isDisplayed());
    }

    public void cancelButton_ShouldRedirectToCart_WhenClicked(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();

        cartPage.redirectToCheckoutStepOnePage();

        checkoutStepOnePage.redirectToCart();
        Assert.assertTrue(cartPage.isOpen());
    }

    public void continueButton_ShouldDisplayCheckoutStepTwo_WhenClicked(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();


        cartPage.redirectToCheckoutStepOnePage();
        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(), validUser.postalCode());

        Assert.assertTrue(checkoutStepTwoPage.isDisplayed());
    }

    public void continueButton_ShouldRedirectToCheckoutStepTwo_WhenClicked() {
        loginSuccessfully();
        inventoryPage.redirectToCartPage();

        cartPage.redirectToCheckoutStepOnePage();

        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(), validUser.postalCode());
        Assert.assertTrue(checkoutStepTwoPage.isOpen());
    }

    public void continueButtonClick_ShouldDisplayError_WhenPostalCodeLengthIs7(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();

        cartPage.redirectToCheckoutStepOnePage();

        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(),
                TestFixture.invalidUser().postalCodeWith().length(7));
        Assert.assertTrue(checkoutStepOnePage.isErrorDisplayed());
    }

    public void errorText_ShouldShowPostalCodeLengthMessage_WhenPostalCodeLengthIs7(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();

        cartPage.redirectToCheckoutStepOnePage();
        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(),
                TestFixture.invalidUser().postalCodeWith().length(7));
        Assert.assertEquals(checkoutStepOnePage.getCurrentErrorText(), UserDataErrors.POST_CODE_LENGTH.message);
    }

    public void continueButtonClick_ShouldDisplayError_WhenPostalCodeContainsLetters(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();
        cartPage.redirectToCheckoutStepOnePage();

        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(),
                TestFixture.invalidUser().postalCodeWith().letter());
        Assert.assertTrue(checkoutStepOnePage.isErrorDisplayed());
    }

    public void errorText_ShouldShowPostalCodeDigitsOnlyMessage_WhenPostalCodeContainsLetters(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();

        cartPage.redirectToCheckoutStepOnePage();
        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(),
                TestFixture.invalidUser().postalCodeWith().letter());
        Assert.assertEquals(checkoutStepOnePage.getCurrentErrorText(), UserDataErrors.POSTAL_CODE_DIGITS_ONLY.message);
    }

    public void continueButtonClick_ShouldDisplayError_WhenPostalCodeContainsSpecialChars(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();

        cartPage.redirectToCheckoutStepOnePage();


        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(),
                TestFixture.invalidUser().postalCodeWith().specialChar());
        Assert.assertTrue(checkoutStepOnePage.isErrorDisplayed());
    }

    public void errorText_ShouldShowPostalCodeDigitsOnlyMessage_WhenPostalCodeContainsSpecialChars(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();
        cartPage.redirectToCheckoutStepOnePage();

        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(),
                TestFixture.invalidUser().postalCodeWith().specialChar());
        Assert.assertEquals(checkoutStepOnePage.getCurrentErrorText(), UserDataErrors.POSTAL_CODE_DIGITS_ONLY);
    }

    public void continueButtonClick_ShouldDisplayError_WhenPostalCodeLengthIs5(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();
        cartPage.redirectToCheckoutStepOnePage();


        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(),
                TestFixture.invalidUser().postalCodeWith().length(5));
        Assert.assertTrue(checkoutStepOnePage.isErrorDisplayed());
    }

    public void errorText_ShouldShowPostalCodeLengthMessage_WhenPostalCodeLengthIs5(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();
        cartPage.redirectToCheckoutStepOnePage();

        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(),
                TestFixture.invalidUser().postalCodeWith().length(5));

        Assert.assertEquals(checkoutStepOnePage.getCurrentErrorText(), UserDataErrors.POST_CODE_LENGTH.message);
    }

    public void continueButtonClick_ShouldDisplayError_WhenPostalCodeIsEmpty(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();

        cartPage.redirectToCheckoutStepOnePage();

        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(),
                TestFixture.invalidUser().empty());
        Assert.assertTrue(checkoutStepOnePage.isErrorDisplayed());
    }

    public void errorText_ShouldShowPostalCodeIsRequiredMessage_WhenPostCodeEmpty(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();

        cartPage.redirectToCheckoutStepOnePage();

        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(),
                TestFixture.invalidUser().empty());
        Assert.assertEquals(checkoutStepOnePage.getCurrentErrorText(), UserDataErrors.POSTAL_CODE_IS_REQUIRED.message);
    }

    public void continueButtonClick_ShouldDisplayError_WhenFirstNameEmpty(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();

        cartPage.redirectToCheckoutStepOnePage();
        InvalidUser invalidUser = TestFixture.invalidUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(invalidUser.empty(), invalidUser.empty(), invalidUser.empty());
        Assert.assertTrue(checkoutStepOnePage.isErrorDisplayed());
    }

    public void errorText_ShouldBeFirstNameIsRequired_WhenFirstNameEmpty(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();

        cartPage.redirectToCheckoutStepOnePage();

        InvalidUser invalidUser = TestFixture.invalidUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(invalidUser.empty(), invalidUser.empty(), invalidUser.empty());
        Assert.assertEquals(checkoutStepOnePage.getCurrentErrorText(), UserDataErrors.FIRST_NAME_IS_REQUIRED.message);
    }

    public void continueButtonClick_ShouldDisplayError_WhenLastNameEmpty(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();
        cartPage.redirectToCheckoutStepOnePage();
        var invalidUser= TestFixture.invalidUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(TestFixture.validUser().firstName(),
                invalidUser.empty(), invalidUser.empty());
        Assert.assertTrue(checkoutStepOnePage.isErrorDisplayed());
    }

    public void errorText_ShouldBeLastNameIsRequired_WhenLastNameEmpty() {
        loginSuccessfully();
        inventoryPage.redirectToCartPage();

        cartPage.redirectToCheckoutStepOnePage();
        var invalidUser= TestFixture.invalidUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(TestFixture.validUser().firstName(),
                invalidUser.empty(), invalidUser.empty());
        Assert.assertEquals(checkoutStepOnePage.getCurrentErrorText(), UserDataErrors.LAST_NAME_IS_REQUIRED.message);
    }
}
