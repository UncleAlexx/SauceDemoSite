package saucedemoSiteTests.enums;

public enum LoginErrors {
    INVALID_CREDENTIALS("Epic sadface: Username and password do not match any user in this service"),
    USER_LOCKET_OUT("Epic sadface: Sorry, this user has been locked out.");

    public final String message;

    LoginErrors(String message) {
        this.message = message;
    }
}
