package saucedemoSiteTests.interfaces;

import saucedemoSiteTests.views.User;

public interface IInvalidUser extends IInvalidPostalCodeContainer {
    User user();
    String login();
    String password();
    String firstName();
    String postalCode();
    String lastName();

    default String empty() {
        return "";
    }
}
