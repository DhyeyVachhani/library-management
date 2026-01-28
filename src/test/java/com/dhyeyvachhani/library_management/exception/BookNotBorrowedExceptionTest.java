package com.dhyeyvachhani.library_management.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BookNotBorrowedExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String message = "Book not borrowed";
        BookNotBorrowedException exception = new BookNotBorrowedException(message);

        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMemberIdAndBookId() {
        Long memberId = 123L;
        Long bookId = 456L;
        BookNotBorrowedException exception = new BookNotBorrowedException(memberId, bookId);

        assertEquals("Member 123 has not borrowed book 456", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithDifferentIds() {
        Long memberId = 999L;
        Long bookId = 888L;
        BookNotBorrowedException exception = new BookNotBorrowedException(memberId, bookId);

        assertEquals("Member 999 has not borrowed book 888", exception.getMessage());
    }

    @Test
    void testIsRuntimeException() {
        BookNotBorrowedException exception = new BookNotBorrowedException("Test");
        assertTrue(exception instanceof RuntimeException);
    }
}
