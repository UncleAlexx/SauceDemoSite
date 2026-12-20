package saucedemoSiteTests.services;

import saucedemoSiteTests.views.User;

import java.util.List;
import java.util.Random;

public class TestFixture {
    private static List<User> CURRENT_EXISTING_USERS;
    private static InvalidUser CURRENT_INVALID_USER;

    public static void setCurrentExistingUsers(List<User> currentExistingUsers){
        CURRENT_EXISTING_USERS = currentExistingUsers;
        CURRENT_INVALID_USER = new InvalidUser(CURRENT_EXISTING_USERS);
    }

    public static User validUser(){
        return CURRENT_EXISTING_USERS.get(new Random().nextInt(0, CURRENT_EXISTING_USERS.size()));
    }

    public static InvalidUser invalidUser(){
        return CURRENT_INVALID_USER;
    }
}
