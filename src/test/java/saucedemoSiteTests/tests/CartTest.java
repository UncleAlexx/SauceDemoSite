package saucedemoSiteTests.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import java.util.Arrays;

@Test
public class CartTest extends BaseTest {

    public void addedToCartGoodsNames_ShouldDisplayInCart_WhenClicked(){
        addRandomGoodsInInventorySignedIn();
        var addedGoods = inventoryPage.addedToCartGoodsNames();
        inventoryPage.redirectToCartPage();
        Assert.assertEquals(addedGoods, cartPage.goodsNames());
    }

    public void removeButtonInInventoryClick_ShouldDecrementCartBadgeCounter_WhenClicked(){
        loginSuccessfully();
        var randomNumberIndex = clickOnRandomGoodButton(RANDOM_INVENTORY_GOODS_BUTTON_CLICKER);
        var cartBadgeCounter = cartPage.getCartBadgeCounter();

        inventoryPage.clickOnNestedInGoodButtonByIndex(randomNumberIndex);
        Assert.assertEquals(cartPage.getCartBadgeCounter(), cartBadgeCounter - 1);
    }

    public void removeButtonInCartClick_ShouldDecrementCartBadgeCounter_WhenClicked(){
        loginSuccessfully();
        clickOnRandomGoodButton(RANDOM_INVENTORY_GOODS_BUTTON_CLICKER);

        var cartBadgeCounter = cartPage.getCartBadgeCounter();
        inventoryPage.redirectToCartPage();
        cartPage.clickOnButton(0);
        Assert.assertEquals(cartPage.getCartBadgeCounter(),  cartBadgeCounter - 1);
    }

    public void addButtonClick_ShouldIncrementCartBadgeCounter_WhenClicked(){
        loginSuccessfully();
        var cartBadgeCounter = cartPage.getCartBadgeCounter();
        clickOnRandomGoodButton(RANDOM_INVENTORY_GOODS_BUTTON_CLICKER);
        Assert.assertEquals(cartPage.getCartBadgeCounter(), cartBadgeCounter + 1);
    }

    public void removeButtonClick_ShouldRemoveAssociatedGood_WhenClicked(){
        loginSuccessfully();
        clickOnRandomGoodButton(RANDOM_INVENTORY_GOODS_BUTTON_CLICKER);
        inventoryPage.redirectToCartPage();
        var removedGoodId = clickOnRandomGoodButton(RANDOM_CART_GOODS_BUTTON_CLICKER);

        Assert.assertEquals(Arrays.binarySearch(cartPage.getGoodsIds(), removedGoodId), -1);
    }

    public void continueShoppingButton_ShouldRedirectToInventory_WhenClicked(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();
        cartPage.redirectToInventoryPage();
        Assert.assertTrue(inventoryPage.isOpen());
    }

    public void continueShoppingButton_ShouldDisplayInventory_WhenClicked(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();
        cartPage.redirectToInventoryPage();
        Assert.assertTrue(inventoryPage.isDisplayed());
    }

    public void checkoutButton_ShouldRedirectToCheckoutStepOne_WhenClicked(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();
        Assert.assertTrue(cartPage.isOpen());
    }

    public void checkoutButton_ShouldDisplayCheckoutStepOne_WhenClicked(){
        loginSuccessfully();
        inventoryPage.redirectToCartPage();
        Assert.assertTrue(cartPage.isDisplayed());
    }
}
