package saucedemoSiteTests.enums;

public enum UserDataErrors {
    POST_CODE_LENGTH ("Error: Postal Code should be 6 characters long"),
    POSTAL_CODE_DIGITS_ONLY("Error: Postal Code should contain digits only"),
    POSTAL_CODE_IS_REQUIRED("Error: Postal Code is required"),
    FIRST_NAME_IS_REQUIRED("Error: First Name is required"),
    LAST_NAME_IS_REQUIRED("Error: Last Name is required");

    public final String message;

    UserDataErrors(String message) {
        this.message = message;
    }
}