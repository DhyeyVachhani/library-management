package com.dhyeyvachhani.library_management.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BookNotAvailableExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String message = "Book not available";
        BookNotAvailableException exception = new BookNotAvailableException(message);

        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithBookId() {
        Long bookId = 123L;
        BookNotAvailableException exception = new BookNotAvailableException(bookId);

        assertEquals("Book ID 123 has no copies available", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithDifferentBookId() {
        Long bookId = 999L;
        BookNotAvailableException exception = new BookNotAvailableException(bookId);

        assertEquals("Book ID 999 has no copies available", exception.getMessage());
    }

    @Test
    void testIsRuntimeException() {
        BookNotAvailableException exception = new BookNotAvailableException("Test");
        assertTrue(exception instanceof RuntimeException);
    }
}
