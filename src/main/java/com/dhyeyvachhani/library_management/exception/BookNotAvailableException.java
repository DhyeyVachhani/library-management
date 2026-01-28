package com.dhyeyvachhani.library_management.exception;

public class BookNotAvailableException extends RuntimeException {

    public BookNotAvailableException(String message) {
        super(message);
    }

    public BookNotAvailableException(Long bookId) {
        super(String.format("Book ID %d has no copies available", bookId));
    }
}
