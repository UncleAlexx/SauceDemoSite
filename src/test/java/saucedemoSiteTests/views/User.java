package saucedemoSiteTests.views;

public record User(String login, String password, String firstName, String lastName, String postalCode){
    public User(String login, String password) {
        this(login, password, "", "", "");
    }
}