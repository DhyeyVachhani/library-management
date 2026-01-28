package com.dhyeyvachhani.library_management.service;

import com.dhyeyvachhani.library_management.exception.BookNotAvailableException;
import com.dhyeyvachhani.library_management.exception.BookNotBorrowedException;
import com.dhyeyvachhani.library_management.exception.BorrowingLimitExceededException;
import com.dhyeyvachhani.library_management.exception.ResourceNotFoundException;
import com.dhyeyvachhani.library_management.model.Book;
import com.dhyeyvachhani.library_management.repository.BookRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private MemberService memberService;

    @InjectMocks
    private BookService bookService;

    private Book testBook;

    @BeforeEach
    void setUp() {
        testBook = new Book("Test Book", "Test Author", 5);
        testBook.setId(1L);
        testBook.setAvailableCopies(5);
    }

    @Test
    void testAddBook() {
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> {
            Book book = invocation.getArgument(0);
            book.setId(1L);
            return book;
        });

        bookService.addBook("New Book", "New Author", 3);

        ArgumentCaptor<Book> bookCaptor = ArgumentCaptor.forClass(Book.class);
        verify(bookRepository, times(1)).save(bookCaptor.capture());
        Book savedBook = bookCaptor.getValue();
        assertEquals("New Book", savedBook.getTitle());
        assertEquals("New Author", savedBook.getAuthor());
        assertEquals(3, savedBook.getTotalCopies());
        assertEquals(3, savedBook.getAvailableCopies());
    }

    @Test
    void testAddBookWithSingleCopy() {
        when(bookRepository.save(any(Book.class))).thenAnswer(invocation -> {
            Book book = invocation.getArgument(0);
            book.setId(1L);
            return book;
        });

        bookService.addBook("Single Copy Book", "Author", 1);

        ArgumentCaptor<Book> bookCaptor = ArgumentCaptor.forClass(Book.class);
        verify(bookRepository, times(1)).save(bookCaptor.capture());
        Book savedBook = bookCaptor.getValue();
        assertEquals(1, savedBook.getTotalCopies());
        assertEquals(1, savedBook.getAvailableCopies());
    }

    @Test
    void testBorrowBook_Success() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));
        when(bookRepository.save(any(Book.class))).thenReturn(testBook);

        bookService.borrowBook(1L, 1L);

        verify(bookRepository, times(1)).save(any(Book.class));
        verify(memberService, times(1)).addBorrowedBook(eq(1L), any(Book.class));
        verify(memberService, times(1)).checkBorrowingLimit(1L);
    }

    @Test
    void testBorrowBook_MemberNotFound_HandledInMemberService() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));
        doThrow(ResourceNotFoundException.class).when(memberService).checkBorrowingLimit(1L);

        assertThrows(ResourceNotFoundException.class, () -> {
            bookService.borrowBook(1L, 1L);
        });

        verify(bookRepository, never()).save(any());
    }

    @Test
    void testBorrowBook_BookNotFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            bookService.borrowBook(1L, 1L);
        });

        verify(bookRepository, never()).save(any());
    }

    @Test
    void testBorrowBook_NoCopiesAvailable() {
        testBook.setAvailableCopies(0);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));

        assertThrows(BookNotAvailableException.class, () -> {
            bookService.borrowBook(1L, 1L);
        });

        verify(bookRepository, never()).save(any());
    }

    @Test
    void testBorrowBook_BorrowingLimitExceeded() {
        doThrow(BorrowingLimitExceededException.class).when(memberService).checkBorrowingLimit(1L);
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));

        assertThrows(BorrowingLimitExceededException.class, () -> {
            bookService.borrowBook(1L, 1L);
        });

        verify(bookRepository, never()).save(any());
    }

    @Test
    void testReturnBook_Success() {
        testBook.setAvailableCopies(4);

        when(memberService.removeBorrowedBook(1L, 1L)).thenReturn(testBook);
        when(bookRepository.save(any(Book.class))).thenReturn(testBook);

        bookService.returnBook(1L, 1L);

        verify(memberService, times(1)).removeBorrowedBook(1L, 1L);
        verify(bookRepository, times(1)).save(any(Book.class));
        assertEquals(5, testBook.getAvailableCopies());
    }

    @Test
    void testReturnBook_MemberNotFound() {
        when(memberService.removeBorrowedBook(1L, 1L)).thenThrow(ResourceNotFoundException.class);

        assertThrows(ResourceNotFoundException.class, () -> {
            bookService.returnBook(1L, 1L);
        });

        verify(bookRepository, never()).save(any());
    }

    @Test
    void testReturnBook_BookNotBorrowed() {
        when(memberService.removeBorrowedBook(1L, 1L)).thenThrow(BookNotBorrowedException.class);

        assertThrows(BookNotBorrowedException.class, () -> {
            bookService.returnBook(1L, 1L);
        });

        verify(bookRepository, never()).save(any());
    }

    @Test
    void testCheckAvailability_Success() {
        when(bookRepository.findById(1L)).thenReturn(Optional.of(testBook));

        bookService.checkAvailability(1L);

        verify(bookRepository, times(1)).findById(1L);
    }

    @Test
    void testCheckAvailability_BookNotFound() {
        when(bookRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            bookService.checkAvailability(1L);
        });
    }

    @Test
    void testDisplayLibraryStatus() {
        Book book1 = new Book("Book 1", "Author 1", 5);
        book1.setAvailableCopies(3);
        Book book2 = new Book("Book 2", "Author 2", 3);
        book2.setAvailableCopies(1);

        when(bookRepository.findAll()).thenReturn(Arrays.asList(book1, book2));

        bookService.displayLibraryStatus();

        verify(bookRepository, times(2)).findAll();
    }

    @Test
    void testDisplayLibraryStatus_EmptyLibrary() {
        when(bookRepository.findAll()).thenReturn(new ArrayList<>());

        bookService.displayLibraryStatus();

        verify(bookRepository, times(2)).findAll();
    }
}
