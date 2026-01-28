package com.dhyeyvachhani.library_management.command;

import com.dhyeyvachhani.library_management.service.BookService;
import com.dhyeyvachhani.library_management.service.MemberService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import java.util.List;

@Slf4j
@Component
public class CommandProcessor {

    private final BookService bookService;
    private final MemberService memberService;

    public CommandProcessor(BookService bookService, MemberService memberService) {
        this.bookService = bookService;
        this.memberService = memberService;
    }

    public void processCommands(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                processLine(line.trim());
            }
        } catch (IOException e) {
            log.error("Error reading file: {}", e.getMessage(), e);
        }
    }

    private void processLine(String line) {
        if (line.isEmpty())
            return;

        List<String> parts = List.of(line.split("\\s+"));
        if (parts.isEmpty())
            return;

        String command = parts.get(0);

        try {
            switch (command) {
                case "add_book":
                    if (parts.size() < 4) {
                        log.error("Invalid arguments for add_book");
                        break;
                    }
                    String title = parts.get(1);
                    String author = parts.get(2);
                    int copies = Integer.parseInt(parts.get(3));
                    bookService.addBook(title, author, copies);
                    break;
                case "register_member":
                    if (parts.size() < 2) {
                        log.error("Invalid arguments for register_member");
                        break;
                    }
                    String memberName = parts.get(1);
                    memberService.registerMember(memberName);
                    break;
                case "borrow_book":
                    if (parts.size() < 3) {
                        log.error("Invalid arguments for borrow_book");
                        break;
                    }
                    Long bwMemberId = Long.parseLong(parts.get(1));
                    Long bwBookId = Long.parseLong(parts.get(2));
                    bookService.borrowBook(bwMemberId, bwBookId);
                    break;
                case "return_book":
                    if (parts.size() < 3) {
                        log.error("Invalid arguments for return_book");
                        break;
                    }
                    Long retMemberId = Long.parseLong(parts.get(1));
                    Long retBookId = Long.parseLong(parts.get(2));
                    bookService.returnBook(retMemberId, retBookId);
                    break;
                case "check_availability":
                    if (parts.size() < 2) {
                        log.error("Invalid arguments for check_availability");
                        break;
                    }
                    Long chkBookId = Long.parseLong(parts.get(1));
                    bookService.checkAvailability(chkBookId);
                    break;
                case "display_member_books":
                    if (parts.size() < 2) {
                        log.error("Invalid arguments for display_member_books");
                        break;
                    }
                    Long dispMemberId = Long.parseLong(parts.get(1));
                    memberService.displayMemberBooks(dispMemberId);
                    break;
                case "display_library_status":
                    bookService.displayLibraryStatus();
                    break;
                default:
                    log.warn("Unknown command: {}", command);
            }
        } catch (NumberFormatException e) {
            log.error("Invalid number format in command: {}", line);
        } catch (RuntimeException e) {
            // Custom exceptions (ResourceNotFoundException, BookNotAvailableException,
            // etc.) are already
            // logged and printed in the service layer, so we just log the exception here
            // without re-printing
            log.debug("Exception caught in command processor: {}", e.getMessage());
        } catch (Exception e) {
            log.error("Error processing command: {} - {}", line, e.getMessage(), e);
        }
    }
}
