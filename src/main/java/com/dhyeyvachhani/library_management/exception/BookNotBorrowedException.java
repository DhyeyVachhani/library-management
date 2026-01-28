package com.dhyeyvachhani.library_management.exception;

public class BookNotBorrowedException extends RuntimeException {

    public BookNotBorrowedException(String message) {
        super(message);
    }

    public BookNotBorrowedException(Long memberId, Long bookId) {
        super(String.format("Member %d has not borrowed book %d", memberId, bookId));
    }
}
