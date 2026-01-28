package com.dhyeyvachhani.library_management.service;

import com.dhyeyvachhani.library_management.exception.BookNotAvailableException;
import com.dhyeyvachhani.library_management.exception.ResourceNotFoundException;
import com.dhyeyvachhani.library_management.model.Book;
import com.dhyeyvachhani.library_management.repository.BookRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Slf4j
@Service
public class BookService {

    private final BookRepository bookRepository;
    private final MemberService memberService;

    public BookService(BookRepository bookRepository, MemberService memberService) {
        this.bookRepository = bookRepository;
        this.memberService = memberService;
    }

    @Transactional
    public void addBook(String title, String author, int copies) {
        Book book = new Book(title, author, copies);
        bookRepository.save(book);
        String copyText = copies == 1 ? " copy" : " copies";
        log.info("Book \"{}\" by {} added with book ID {} ({} {})", title, author, book.getId(), copies, copyText);
    }

    @Transactional
    public void borrowBook(Long memberId, Long bookId) {
        Optional<Book> bookOpt = bookRepository.findById(bookId);
        if (bookOpt.isEmpty()) {
            log.error("Book ID {} not found", bookId);
            throw new ResourceNotFoundException("Book", bookId);
        }
        Book book = bookOpt.get();

        if (book.getAvailableCopies() <= 0) {
            log.error("Cannot borrow book: No copies available");
            throw new BookNotAvailableException(bookId);
        }

        memberService.checkBorrowingLimit(memberId);

        book.setAvailableCopies(book.getAvailableCopies() - 1);
        bookRepository.save(book);
        memberService.addBorrowedBook(memberId, book);
    }

    @Transactional
    public void returnBook(Long memberId, Long bookId) {
        Book bookToReturn = memberService.removeBorrowedBook(memberId, bookId);
        bookToReturn.setAvailableCopies(bookToReturn.getAvailableCopies() + 1);
        bookRepository.save(bookToReturn);
    }

    @Transactional(readOnly = true)
    public void checkAvailability(Long bookId) {
        Optional<Book> bookOpt = bookRepository.findById(bookId);
        if (bookOpt.isEmpty()) {
            log.error("Book ID {} not found", bookId);
            throw new ResourceNotFoundException("Book", bookId);
        }
        Book book = bookOpt.get();
        String copyText = book.getAvailableCopies() == 1 ? " copy" : " copies";
        log.info("Book ID {} availability: {} {} available", book.getId(), book.getAvailableCopies(), copyText);
    }

    @Transactional(readOnly = true)
    public void displayLibraryStatus() {
        long totalCopies = bookRepository.findAll().stream().mapToInt(Book::getTotalCopies).sum();
        long totalAvailable = bookRepository.findAll().stream().mapToInt(Book::getAvailableCopies).sum();
        long totalBorrowed = totalCopies - totalAvailable;

        log.info("Library Status - Total books: {}, Borrowed: {}, Available: {}", totalCopies, totalBorrowed,
                totalAvailable);
    }
}
