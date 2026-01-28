package com.dhyeyvachhani.library_management;

import com.dhyeyvachhani.library_management.command.CommandProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LibraryManagementApplicationTest {

    @Mock
    private CommandProcessor commandProcessor;

    @InjectMocks
    private LibraryManagementApplication application;

    @Test
    void testRun_WithArguments() throws Exception {
        String[] args = {"test_file.txt"};

        application.run(args);

        verify(commandProcessor, times(1)).processCommands("test_file.txt");
    }

    @Test
    void testRun_WithMultipleArguments() throws Exception {
        String[] args = {"test_file.txt", "extra_arg"};

        application.run(args);

        verify(commandProcessor, times(1)).processCommands("test_file.txt");
    }

    @Test
    void testRun_WithNoArguments() throws Exception {
        String[] args = {};

        application.run(args);

        verify(commandProcessor, never()).processCommands(anyString());
    }

    @Test
    void testRun_WithEmptyString() throws Exception {
        String[] args = {""};

        application.run(args);

        verify(commandProcessor, times(1)).processCommands("");
    }

    @Test
    void testRun_WithNullArgs() throws Exception {
        String[] args = null;

        // This should handle null gracefully or throw NPE
        try {
            application.run(args);
        } catch (Exception e) {
            // Expected behavior - either handles null or throws exception
        }
    }

    @Test
    void testRun_CommandProcessorThrowsException() throws Exception {
        String[] args = {"test_file.txt"};
        doThrow(new RuntimeException("File not found")).when(commandProcessor).processCommands("test_file.txt");

        try {
            application.run(args);
        } catch (Exception e) {
            // Exception is expected to propagate
        }

        verify(commandProcessor, times(1)).processCommands("test_file.txt");
    }
}
