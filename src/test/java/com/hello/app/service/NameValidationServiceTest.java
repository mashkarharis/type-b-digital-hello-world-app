package com.hello.app.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NameValidationServiceTest {

    private final NameValidationService service = new NameValidationService();

    @Test
    void shouldReturnFalse_whenNameIsNull() {
        assertFalse(service.isValid(null));
    }

    @Test
    void shouldReturnFalse_whenNameIsEmpty() {
        assertFalse(service.isValid(""));
        assertFalse(service.isValid("   "));
    }

    @Test
    void shouldReturnFalse_whenNameStartsWithNonAlphabet() {
        assertFalse(service.isValid("1John"));
        assertFalse(service.isValid("_Mary"));
        assertFalse(service.isValid("!Alice"));
    }

    @Test
    void shouldReturnTrue_whenNameStartsWithAtoM() {
        assertTrue(service.isValid("Alice"));
        assertTrue(service.isValid("mary"));
        assertTrue(service.isValid("   Bob"));
    }

    @Test
    void shouldReturnFalse_whenNameStartsWithNtoZ() {
        assertFalse(service.isValid("Nancy"));
        assertFalse(service.isValid("Zack"));
        assertFalse(service.isValid("Oliver"));
    }
}
