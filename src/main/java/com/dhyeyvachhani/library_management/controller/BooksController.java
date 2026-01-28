package com.dhyeyvachhani.library_management.controller;

import com.dhyeyvachhani.library_management.model.Book;
import com.dhyeyvachhani.library_management.service.BookService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
public class BooksController {

    private final BookService bookService;

    public BooksController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public void addBook(@RequestBody Book book) {
        bookService.addBook(book.getTitle(), book.getAuthor(), book.getTotalCopies());
    }

    @GetMapping("/{id}")
    public void checkAvailability(@PathVariable Long id) {
        bookService.checkAvailability(id);
    }

    @GetMapping("/status")
    public void displayLibraryStatus() {
        bookService.displayLibraryStatus();
    }
}
