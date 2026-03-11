package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PasswordValidator {

    public String evaluatePasswordStrength(String password) {

        if (password == null || password.length() < 8) {
            return "Yếu";
        }

        boolean hasUpper = password.matches(".*[A-Z].*");
        boolean hasLower = password.matches(".*[a-z].*");
        boolean hasNumber = password.matches(".*\\d.*");
        boolean hasSpecial = password.matches(".*[^a-zA-Z0-9].*");

        if (hasUpper && hasLower && hasNumber && hasSpecial) {
            return "Mạnh";
        }

        if (hasUpper || hasLower || hasNumber || hasSpecial) {
            return "Trung bình";
        }

        return "Yếu";
    }
}

public class ex4 {

    PasswordValidator validator = new PasswordValidator();

    @Test
    void testStrongPassword() {
        assertEquals("Mạnh",
                validator.evaluatePasswordStrength("Abc123!@"));
    }

    @Test
    void testMediumPasswords() {
        assertAll(
                () -> assertEquals("Trung bình",
                        validator.evaluatePasswordStrength("abc123!@")),
                () -> assertEquals("Trung bình",
                        validator.evaluatePasswordStrength("ABC123!@")),
                () -> assertEquals("Trung bình",
                        validator.evaluatePasswordStrength("Abcdef!@")),
                () -> assertEquals("Trung bình",
                        validator.evaluatePasswordStrength("Abc12345")));
    }

    @Test
    void testWeakPasswords() {
        assertAll(
                () -> assertEquals("Yếu",
                        validator.evaluatePasswordStrength("Ab1!")),
                () -> assertEquals("Yếu",
                        validator.evaluatePasswordStrength("password")),
                () -> assertEquals("Yếu",
                        validator.evaluatePasswordStrength("ABC12345")));
    }
}