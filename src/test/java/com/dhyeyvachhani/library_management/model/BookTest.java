package com.dhyeyvachhani.library_management.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BookTest {

    @Test
    void testNoArgsConstructor() {
        Book book = new Book();
        assertNotNull(book);
        assertNull(book.getId());
        assertNull(book.getTitle());
        assertNull(book.getAuthor());
        assertEquals(0, book.getTotalCopies());
        assertEquals(0, book.getAvailableCopies());
    }

    @Test
    void testConstructorWithParameters() {
        String title = "Test Book";
        String author = "Test Author";
        int copies = 5;

        Book book = new Book(title, author, copies);

        assertEquals(title, book.getTitle());
        assertEquals(author, book.getAuthor());
        assertEquals(copies, book.getTotalCopies());
        assertEquals(copies, book.getAvailableCopies());
    }

    @Test
    void testSettersAndGetters() {
        Book book = new Book();

        Long id = 1L;
        String title = "New Book";
        String author = "New Author";
        int totalCopies = 10;
        int availableCopies = 7;

        book.setId(id);
        book.setTitle(title);
        book.setAuthor(author);
        book.setTotalCopies(totalCopies);
        book.setAvailableCopies(availableCopies);

        assertEquals(id, book.getId());
        assertEquals(title, book.getTitle());
        assertEquals(author, book.getAuthor());
        assertEquals(totalCopies, book.getTotalCopies());
        assertEquals(availableCopies, book.getAvailableCopies());
    }

    @Test
    void testConstructorWithZeroCopies() {
        Book book = new Book("Title", "Author", 0);
        assertEquals(0, book.getTotalCopies());
        assertEquals(0, book.getAvailableCopies());
    }

    @Test
    void testConstructorWithSingleCopy() {
        Book book = new Book("Title", "Author", 1);
        assertEquals(1, book.getTotalCopies());
        assertEquals(1, book.getAvailableCopies());
    }
}
