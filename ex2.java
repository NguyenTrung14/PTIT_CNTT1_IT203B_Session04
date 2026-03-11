package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AgeValidator {

    public boolean isValidAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative");
        }
        return age >= 18;
    }
}

public class ex2 {

    @Test
    void TC01_age18_valid() {
        AgeValidator validator = new AgeValidator();
        boolean result = validator.isValidAge(18);
        assertEquals(true, result);
    }

    @Test
    void TC02_age17_invalid() {
        AgeValidator validator = new AgeValidator();
        boolean result = validator.isValidAge(17);
        assertEquals(false, result);
    }

    @Test
    void TC03_negativeAge_exception() {
        AgeValidator validator = new AgeValidator();
        assertThrows(IllegalArgumentException.class, () -> {
            validator.isValidAge(-1);
        });
    }
}