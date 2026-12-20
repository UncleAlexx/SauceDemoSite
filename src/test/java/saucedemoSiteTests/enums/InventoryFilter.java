package saucedemoSiteTests.enums;

import org.openqa.selenium.By;

public enum InventoryFilter {
    PRICES_HIGH_TO_LOW(By.xpath("//option[@value='hilo']")),
    PRICES_LOW_TO_HIGH(By.xpath("//option[@value='lohi']")),
    NAMES_ASC(By.xpath("//option[@value='az']")),
    NAMES_DESC(By.xpath("//option[@value='za']"));

    public final By locator;

    InventoryFilter(By locator){
        this.locator = locator;
    }
}
