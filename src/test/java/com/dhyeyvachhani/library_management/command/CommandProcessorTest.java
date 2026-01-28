package com.dhyeyvachhani.library_management.command;

import com.dhyeyvachhani.library_management.service.BookService;
import com.dhyeyvachhani.library_management.service.MemberService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CommandProcessorTest {

    @Mock
    private BookService bookService;

    @Mock
    private MemberService memberService;

    @InjectMocks
    private CommandProcessor commandProcessor;

    @TempDir
    Path tempDir;

    @Test
    void testProcessCommands_AddBook() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("add_book Gatsby Scott 5\n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(bookService, times(1)).addBook("Gatsby", "Scott", 5);
    }

    @Test
    void testProcessCommands_RegisterMember() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("register_member Alice\n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(memberService, times(1)).registerMember("Alice");
    }

    @Test
    void testProcessCommands_BorrowBook() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("borrow_book 1 2\n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(bookService, times(1)).borrowBook(1L, 2L);
    }

    @Test
    void testProcessCommands_ReturnBook() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("return_book 1 2\n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(bookService, times(1)).returnBook(1L, 2L);
    }

    @Test
    void testProcessCommands_CheckAvailability() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("check_availability 1\n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(bookService, times(1)).checkAvailability(1L);
    }

    @Test
    void testProcessCommands_DisplayMemberBooks() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("display_member_books 1\n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(memberService, times(1)).displayMemberBooks(1L);
    }

    @Test
    void testProcessCommands_DisplayLibraryStatus() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("display_library_status\n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(bookService, times(1)).displayLibraryStatus();
    }

    @Test
    void testProcessCommands_MultipleCommands() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("add_book Book1 Author1 3\n");
            writer.write("register_member Member1\n");
            writer.write("borrow_book 1 1\n");
            writer.write("display_library_status\n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(bookService, times(1)).addBook("Book1", "Author1", 3);
        verify(memberService, times(1)).registerMember("Member1");
        verify(bookService, times(1)).borrowBook(1L, 1L);
        verify(bookService, times(1)).displayLibraryStatus();
    }

    @Test
    void testProcessCommands_EmptyLines() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("add_book Book1 Author1 3\n");
            writer.write("\n");
            writer.write("register_member Member1\n");
            writer.write("   \n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(bookService, times(1)).addBook("Book1", "Author1", 3);
        verify(memberService, times(1)).registerMember("Member1");
    }

    @Test
    void testProcessCommands_UnknownCommand() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("unknown_command arg1 arg2\n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(bookService, never()).addBook(anyString(), anyString(), anyInt());
    }

    @Test
    void testProcessCommands_InvalidArguments_AddBook() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("add_book \"Book 1\"\n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(bookService, never()).addBook(anyString(), anyString(), anyInt());
    }

    @Test
    void testProcessCommands_InvalidArguments_RegisterMember() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("register_member\n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(memberService, never()).registerMember(anyString());
    }

    @Test
    void testProcessCommands_InvalidNumberFormat() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("borrow_book abc 2\n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(bookService, never()).borrowBook(anyLong(), anyLong());
    }

    @Test
    void testProcessCommands_BasicStrings() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("add_book BookWithNoSpaces AuthorName 5\n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(bookService, times(1)).addBook("BookWithNoSpaces", "AuthorName", 5);
    }

    @Test
    void testProcessCommands_ServiceException() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("borrow_book 1 2\n");
        }

        doThrow(new RuntimeException("Test exception")).when(bookService).borrowBook(1L, 2L);

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(bookService, times(1)).borrowBook(1L, 2L);
    }

    @Test
    void testProcessCommands_FileNotFound() {
        commandProcessor.processCommands("nonexistent_file.txt");

        verify(bookService, never()).addBook(anyString(), anyString(), anyInt());
    }

    @Test
    void testProcessCommands_WithWhitespace() throws IOException {
        File testFile = tempDir.resolve("test.txt").toFile();
        try (FileWriter writer = new FileWriter(testFile)) {
            writer.write("  add_book Book Author 1  \n");
        }

        commandProcessor.processCommands(testFile.getAbsolutePath());

        verify(bookService, times(1)).addBook("Book", "Author", 1);
    }
}
