package com.sandy;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {

    UserService service = new UserService();

    @Test
    void shouldValidateCorrectEmail() {
        assertTrue(service.isValidEmail("teste@email.com"));
    }

    @Test
    void shouldRejectEmailWithoutAtSymbol() {
        assertFalse(service.isValidEmail("testemail.com"));
    }

    @Test
    void shouldValidateStrongPassword() {
        assertTrue(service.isValidPassword("123456"));
    }

    @Test
    void shouldRejectShortPassword() {
        assertFalse(service.isValidPassword("123"));
    }
}