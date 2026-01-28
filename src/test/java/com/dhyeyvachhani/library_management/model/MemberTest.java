package com.dhyeyvachhani.library_management.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MemberTest {

    @Test
    void testNoArgsConstructor() {
        Member member = new Member();
        assertNotNull(member);
        assertNull(member.getId());
        assertNull(member.getName());
        assertNotNull(member.getBorrowedBooks());
        assertTrue(member.getBorrowedBooks().isEmpty());
    }

    @Test
    void testConstructorWithName() {
        String name = "John Doe";
        Member member = new Member(name);

        assertEquals(name, member.getName());
        assertNotNull(member.getBorrowedBooks());
        assertTrue(member.getBorrowedBooks().isEmpty());
    }

    @Test
    void testSettersAndGetters() {
        Member member = new Member();

        Long id = 1L;
        String name = "Jane Doe";

        member.setId(id);
        member.setName(name);

        assertEquals(id, member.getId());
        assertEquals(name, member.getName());
    }

    @Test
    void testBorrowedBooksList() {
        Member member = new Member("Test Member");
        Book book1 = new Book("Book 1", "Author 1", 1);
        Book book2 = new Book("Book 2", "Author 2", 1);

        member.getBorrowedBooks().add(book1);
        member.getBorrowedBooks().add(book2);

        assertEquals(2, member.getBorrowedBooks().size());
        assertTrue(member.getBorrowedBooks().contains(book1));
        assertTrue(member.getBorrowedBooks().contains(book2));
    }

    @Test
    void testBorrowedBooksListInitialization() {
        Member member = new Member("Test Member");
        assertNotNull(member.getBorrowedBooks());
        assertTrue(member.getBorrowedBooks().isEmpty());
    }
}
