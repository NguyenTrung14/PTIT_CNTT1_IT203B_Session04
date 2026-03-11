package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserValidator {

    public boolean isValidUsername(String username) {
        if (username == null) {
            return false;
        }
        if (username.length() < 6 || username.length() > 20) {
            return false;
        }
        if (username.contains(" ")) {
            return false;
        }
        return true;
    }
}

public class ex1 {

    @Test
    void TC01_validUsername() {
        UserValidator validator = new UserValidator();
        assertTrue(validator.isValidUsername("user123"));
    }

    @Test
    void TC02_usernameTooShort() {
        UserValidator validator = new UserValidator();
        assertFalse(validator.isValidUsername("abc"));
    }

    @Test
    void TC03_usernameHasSpace() {
        UserValidator validator = new UserValidator();
        assertFalse(validator.isValidUsername("user name"));
    }
}