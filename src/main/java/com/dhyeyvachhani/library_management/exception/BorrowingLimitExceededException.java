package com.dhyeyvachhani.library_management.exception;

public class BorrowingLimitExceededException extends RuntimeException {

    public BorrowingLimitExceededException(String message) {
        super(message);
    }

    public BorrowingLimitExceededException(Long memberId, int currentCount, int limit) {
        super(String.format("Member %d has reached borrowing limit (%d/%d books)", memberId, currentCount, limit));
    }
}
