package com.dhyeyvachhani.library_management.exception;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.context.request.WebRequest;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GlobalExceptionHandlerTest {

    @InjectMocks
    private GlobalExceptionHandler globalExceptionHandler;

    @Mock
    private WebRequest webRequest;

    @BeforeEach
    void setUp() {
        when(webRequest.getDescription(false)).thenReturn("uri=/api/books/1");
    }

    @Test
    void testHandleResourceNotFoundException() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Book", 1L);

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleResourceNotFoundException(
                exception, webRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(404, response.getBody().getStatus());
        assertEquals("Not Found", response.getBody().getError());
        assertEquals("Book ID 1 not found", response.getBody().getMessage());
        assertNotNull(response.getBody().getTimestamp());
    }

    @Test
    void testHandleBookNotAvailableException() {
        BookNotAvailableException exception = new BookNotAvailableException("No copies available");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleBookNotAvailableException(
                exception, webRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(409, response.getBody().getStatus());
        assertEquals("Conflict", response.getBody().getError());
        assertEquals("No copies available", response.getBody().getMessage());
    }

    @Test
    void testHandleBorrowingLimitExceededException() {
        BorrowingLimitExceededException exception = new BorrowingLimitExceededException(
                "Borrowing limit reached");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleBorrowingLimitExceededException(
                exception, webRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(409, response.getBody().getStatus());
        assertEquals("Conflict", response.getBody().getError());
        assertEquals("Borrowing limit reached", response.getBody().getMessage());
    }

    @Test
    void testHandleBookNotBorrowedException() {
        BookNotBorrowedException exception = new BookNotBorrowedException("Book not borrowed");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleBookNotBorrowedException(
                exception, webRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(400, response.getBody().getStatus());
        assertEquals("Bad Request", response.getBody().getError());
        assertEquals("Book not borrowed", response.getBody().getMessage());
    }

    @Test
    void testHandleIllegalArgumentException() {
        IllegalArgumentException exception = new IllegalArgumentException("Invalid argument");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleIllegalArgumentException(
                exception, webRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(400, response.getBody().getStatus());
        assertEquals("Bad Request", response.getBody().getError());
        assertEquals("Invalid argument", response.getBody().getMessage());
    }

    @Test
    void testHandleGlobalException() {
        Exception exception = new Exception("Unexpected error");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleGlobalException(
                exception, webRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(500, response.getBody().getStatus());
        assertEquals("Internal Server Error", response.getBody().getError());
        assertEquals("An unexpected error occurred. Please try again later.", response.getBody().getMessage());
    }

    @Test
    void testHandleResourceNotFoundException_WithPath() {
        when(webRequest.getDescription(false)).thenReturn("uri=/api/members/123");
        ResourceNotFoundException exception = new ResourceNotFoundException("Member", 123L);

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleResourceNotFoundException(
                exception, webRequest);

        assertNotNull(response.getBody());
        assertEquals("/api/members/123", response.getBody().getPath());
    }

    @Test
    void testHandleBookNotAvailableException_WithPath() {
        when(webRequest.getDescription(false)).thenReturn("uri=/api/books/borrow");
        BookNotAvailableException exception = new BookNotAvailableException("No copies");

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleBookNotAvailableException(
                exception, webRequest);

        assertNotNull(response.getBody());
        assertEquals("/api/books/borrow", response.getBody().getPath());
    }

    @Test
    void testHandleGlobalException_WithNullMessage() {
        Exception exception = new RuntimeException((String) null);

        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleGlobalException(
                exception, webRequest);

        assertNotNull(response);
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("An unexpected error occurred. Please try again later.", response.getBody().getMessage());
    }

    @Test
    void testErrorResponseTimestamp() {
        ResourceNotFoundException exception = new ResourceNotFoundException("Test");
        ResponseEntity<ErrorResponse> response = globalExceptionHandler.handleResourceNotFoundException(
                exception, webRequest);

        assertNotNull(response.getBody().getTimestamp());
        assertTrue(response.getBody().getTimestamp().isBefore(java.time.LocalDateTime.now().plusSeconds(1)));
    }
}
