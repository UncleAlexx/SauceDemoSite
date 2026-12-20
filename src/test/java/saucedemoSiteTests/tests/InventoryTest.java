package saucedemoSiteTests.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import saucedemoSiteTests.enums.InventoryFilter;

import java.util.Arrays;
import java.util.Comparator;

@Test
public class InventoryTest extends BaseTest {

    private static final String ADD_TO_CART_RAW = "Add to cart";
    private static final String REMOVE_RAW = "Remove";

    public void browserBackArrow_ShouldRedirectToLoginPage_WhenClicked(){
        openPageAsLoggedIn(inventoryPage::redirectToLoginPage);
        Assert.assertTrue(loginPage.isOpen());
    }

    public void browserBackArrow_ShouldDisplayLoginPage_WhenClicked(){
        openPageAsLoggedIn(inventoryPage::redirectToLoginPage);
        Assert.assertTrue(loginPage.isDisplayed());
    }

    public void cartBadge_ShouldRedirectToCartPage_WhenClicked(){
        openPageAsLoggedIn(inventoryPage::redirectToCartPage);
        Assert.assertTrue(cartPage.isOpen());
    }

    public void cartBadge_ShouldDisplayCartPage_WhenClicked(){
        openPageAsLoggedIn(inventoryPage::redirectToCartPage);
        Assert.assertTrue(cartPage.isDisplayed());
    }

    public void removeButtonText_ShouldBeAddToCart_WhenClicked(){
        loginSuccessfully();
        var randomButtonIndex = clickOnRandomGoodButton(RANDOM_INVENTORY_GOODS_BUTTON_CLICKER);
        inventoryPage.clickOnNestedInGoodButtonByIndex(randomButtonIndex);
        Assert.assertEquals(inventoryPage.getNestedInGoodButtonTextByIndex(randomButtonIndex), ADD_TO_CART_RAW);
    }

    public void addToCartButtonText_ShouldBeRemove_WhenClicked(){
        loginSuccessfully();

        int randomIndex = RANDOM_GEN.nextInt(0, inventoryPage.getNestedInGoodButtonsCount());
        inventoryPage.clickOnNestedInGoodButtonByIndex(randomIndex);
        Assert.assertEquals(inventoryPage.getNestedInGoodButtonTextByIndex(randomIndex), REMOVE_RAW);
    }

    public void AZFilter_ShouldOrderGoodsByNamesAsc_WhenApplied(){
        loginSuccessfully();
        var goodsNamesSortedByAsc = inventoryPage.getGoodsNames();
        Arrays.sort(goodsNamesSortedByAsc);
        inventoryPage.applyFilter(InventoryFilter.NAMES_ASC);

        Assert.assertEquals(inventoryPage.getGoodsNames(), goodsNamesSortedByAsc);
    }

    public void ZAFilter_ShouldOrderGoodsByNamesDesc_WhenApplied(){
        loginSuccessfully();
        var goodsNamesSortedByDesc = inventoryPage.getGoodsNames();
        Arrays.sort(goodsNamesSortedByDesc, Comparator.reverseOrder());
        inventoryPage.applyFilter(InventoryFilter.NAMES_DESC);

        Assert.assertEquals(inventoryPage.getGoodsNames(), goodsNamesSortedByDesc);
    }

    public void priceLowToHighFilter_ShouldOrderGoodsByPriceAsc_WhenApplied(){
        loginSuccessfully();
        var goodsPricesSortedByAsc = inventoryPage.getGoodsPrices();
        Arrays.sort(goodsPricesSortedByAsc);
        inventoryPage.applyFilter(InventoryFilter.PRICES_LOW_TO_HIGH);

        Assert.assertEquals(inventoryPage.getGoodsPrices(), goodsPricesSortedByAsc);
    }

    public  void priceHighToLowFilter_ShouldOrderGoodsByPriceDesc_WhenApplied(){
        loginSuccessfully();
        var goodsPricesSortedByDesc = inventoryPage.getGoodsPrices();
        Arrays.sort(goodsPricesSortedByDesc, Comparator.reverseOrder());
        inventoryPage.applyFilter(InventoryFilter.PRICES_HIGH_TO_LOW);

        Assert.assertEquals(inventoryPage.getGoodsPrices(), goodsPricesSortedByDesc);
    }

    private void openPageAsLoggedIn(Runnable pageOpener){
        loginSuccessfully();
        pageOpener.run();
    }
}
