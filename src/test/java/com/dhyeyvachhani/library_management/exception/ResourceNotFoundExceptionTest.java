package com.dhyeyvachhani.library_management.exception;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ResourceNotFoundExceptionTest {

    @Test
    void testConstructorWithMessage() {
        String message = "Resource not found";
        ResourceNotFoundException exception = new ResourceNotFoundException(message);

        assertEquals(message, exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithResourceTypeAndId() {
        String resourceType = "Book";
        Long id = 123L;
        ResourceNotFoundException exception = new ResourceNotFoundException(resourceType, id);

        assertEquals("Book ID 123 not found", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void testConstructorWithMemberType() {
        String resourceType = "Member";
        Long id = 456L;
        ResourceNotFoundException exception = new ResourceNotFoundException(resourceType, id);

        assertEquals("Member ID 456 not found", exception.getMessage());
    }

    @Test
    void testIsRuntimeException() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Test");
        assertTrue(exception instanceof RuntimeException);
    }
}
