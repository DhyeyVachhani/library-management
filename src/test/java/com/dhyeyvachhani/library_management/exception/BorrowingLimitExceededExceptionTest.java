package com.dhyeyvachhani.library_management.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BorrowingLimitExceededExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String message = "Borrowing limit exceeded";
        BorrowingLimitExceededException exception = new BorrowingLimitExceededException(message);

        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMemberIdAndCounts() {
        Long memberId = 123L;
        int currentCount = 3;
        int limit = 3;
        BorrowingLimitExceededException exception = new BorrowingLimitExceededException(memberId, currentCount, limit);

        assertEquals("Member 123 has reached borrowing limit (3/3 books)", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithDifferentValues() {
        Long memberId = 999L;
        int currentCount = 5;
        int limit = 3;
        BorrowingLimitExceededException exception = new BorrowingLimitExceededException(memberId, currentCount, limit);

        assertEquals("Member 999 has reached borrowing limit (5/3 books)", exception.getMessage());
    }

    @Test
    void testIsRuntimeException() {
        BorrowingLimitExceededException exception = new BorrowingLimitExceededException("Test");
        assertTrue(exception instanceof RuntimeException);
    }
}
