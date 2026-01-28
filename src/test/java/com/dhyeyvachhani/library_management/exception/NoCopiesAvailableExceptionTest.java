package com.dhyeyvachhani.library_management.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NoCopiesAvailableExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String message = "No copies available";
        NoCopiesAvailableException exception = new NoCopiesAvailableException(message);

        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testIsRuntimeException() {
        NoCopiesAvailableException exception = new NoCopiesAvailableException("Test");
        assertTrue(exception instanceof RuntimeException);
    }

    @Test
    void testConstructorWithDifferentMessage() {
        String message = "All copies are currently borrowed";
        NoCopiesAvailableException exception = new NoCopiesAvailableException(message);

        assertEquals(message, exception.getMessage());
    }
}
