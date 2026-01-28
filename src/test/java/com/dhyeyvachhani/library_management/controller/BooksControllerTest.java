package com.dhyeyvachhani.library_management.controller;

import com.dhyeyvachhani.library_management.model.Book;
import com.dhyeyvachhani.library_management.service.BookService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BooksControllerTest {

    @Mock
    private BookService bookService;

    @InjectMocks
    private BooksController booksController;

    private Book testBook;

    @BeforeEach
    void setUp() {
        testBook = new Book("Test Book", "Test Author", 5);
        testBook.setId(1L);
    }

    @Test
    void testAddBook() {
        booksController.addBook(testBook);

        verify(bookService, times(1)).addBook(
                eq("Test Book"),
                eq("Test Author"),
                eq(5));
    }

    @Test
    void testAddBook_WithDifferentValues() {
        Book book = new Book("Another Book", "Another Author", 10);
        booksController.addBook(book);

        verify(bookService, times(1)).addBook(
                eq("Another Book"),
                eq("Another Author"),
                eq(10));
    }

    @Test
    void testCheckAvailability() {
        Long bookId = 1L;
        booksController.checkAvailability(bookId);

        verify(bookService, times(1)).checkAvailability(bookId);
    }

    @Test
    void testCheckAvailability_WithDifferentId() {
        Long bookId = 99L;
        booksController.checkAvailability(bookId);

        verify(bookService, times(1)).checkAvailability(bookId);
    }

    @Test
    void testDisplayLibraryStatus() {
        booksController.displayLibraryStatus();

        verify(bookService, times(1)).displayLibraryStatus();
    }
}
