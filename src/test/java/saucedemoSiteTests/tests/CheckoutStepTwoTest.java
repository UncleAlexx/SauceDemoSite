package saucedemoSiteTests.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import saucedemoSiteTests.services.TestFixture;
import saucedemoSiteTests.views.User;

import java.util.Arrays;

@Test
public class CheckoutStepTwoTest extends BaseTest {

    public void cartItemsPricesSum_ShouldBeDisplayed_WhenPageOpens(){
        addRandomGoodsInInventorySignedIn();
        inventoryPage.redirectToCartPage();
        var cartItemsPrices = cartPage.goodsPrices();
        cartPage.redirectToCheckoutStepOnePage();
        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(), validUser.postalCode());
        double displayedTotalPrice = checkoutStepTwoPage.displayedTotalPrice();
        Assert.assertEquals(displayedTotalPrice, Arrays.stream(cartItemsPrices).mapToDouble(x -> x).sum());
    }

    public void cartItemsNames_ShouldBeDisplayed_WhenPageOpens(){
        addRandomGoodsInInventorySignedIn();
        inventoryPage.redirectToCartPage();
        String[] cartGoodsNames = cartPage.goodsNames();

        cartPage.redirectToCheckoutStepOnePage();
        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(), validUser.postalCode());
        String[] checkoutGoodsNames = checkoutStepTwoPage.boughtGoodsNames();
        Arrays.sort(checkoutGoodsNames);
        Arrays.sort(cartGoodsNames);
        Assert.assertEquals(checkoutGoodsNames, cartGoodsNames);
    }

    public void cancelButton_ShouldDisplayInventory_WhenClicked(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();

        cartPage.redirectToCheckoutStepOnePage();
        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(), validUser.postalCode());
        checkoutStepTwoPage.redirectToInventoryPage();
        inventoryPage.isDisplayed();
    }

    public void cancelButton_ShouldRedirectToInventory_WhenClicked(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();
        cartPage.redirectToCheckoutStepOnePage();
        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(), validUser.postalCode());
        checkoutStepTwoPage.redirectToInventoryPage();
        inventoryPage.isOpen();
    }

    public void finishButton_ShouldDisplayCheckoutComplete_WhenClicked(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();
        cartPage.redirectToCheckoutStepOnePage();
        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(), validUser.postalCode());
        checkoutStepTwoPage.redirectToCheckoutCompletePage();
        checkoutCompletePage.isDisplayed();
    }

    public void finishButton_ShouldRedirectToCheckoutComplete_WhenClicked(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();
        cartPage.redirectToCheckoutStepOnePage();
        User validUser = TestFixture.validUser();
        checkoutStepOnePage.toCheckoutStepTwoPage(validUser.firstName(), validUser.lastName(), validUser.postalCode());
        checkoutStepTwoPage.redirectToCheckoutCompletePage();
        checkoutCompletePage.isOpen();
    }
}
