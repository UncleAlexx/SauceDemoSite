package saucedemoSiteTests.services;

import org.openqa.selenium.WebDriver;

public class DriverHolder {
    private static final ThreadLocal<WebDriver> DRIVER_PER_THREAD = new ThreadLocal<>();

    private DriverHolder() { }

    public static WebDriver get(){
        return DRIVER_PER_THREAD.get();
    }

    public static void set(WebDriver driver){
        DRIVER_PER_THREAD.set(driver);
    }
}
