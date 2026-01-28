package com.dhyeyvachhani.library_management.service;

import com.dhyeyvachhani.library_management.exception.BorrowingLimitExceededException;
import com.dhyeyvachhani.library_management.exception.ResourceNotFoundException;
import com.dhyeyvachhani.library_management.model.Book;
import com.dhyeyvachhani.library_management.model.Member;
import com.dhyeyvachhani.library_management.repository.MemberRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.stream.Collectors;

@Slf4j
@Service
public class MemberService {

    private final MemberRepository memberRepository;
    private static final int MAX_BORROWING_LIMIT = 3;

    public MemberService(MemberRepository memberRepository) {
        this.memberRepository = memberRepository;
    }

    @Transactional
    public void registerMember(String name) {
        Member member = new Member(name);
        memberRepository.save(member);
        log.info("Member registered with member ID {}: {}", member.getId(), name);
    }

    @Transactional(readOnly = true)
    public Member getMemberById(Long memberId) {
        Optional<Member> memberOpt = memberRepository.findById(memberId);
        if (memberOpt.isEmpty()) {
            log.error("Member ID {} not found", memberId);
            throw new ResourceNotFoundException("Member", memberId);
        }
        return memberOpt.get();
    }

    @Transactional(readOnly = true)
    public void displayMemberBooks(Long memberId) {
        Member member = getMemberById(memberId);

        if (member.getBorrowedBooks().isEmpty()) {
            log.info("Member {} books: (none)", member.getId());
        } else {
            String bookList = member.getBorrowedBooks().stream()
                    .map(b -> "\"" + b.getTitle() + "\" (ID: " + b.getId() + ")")
                    .collect(Collectors.joining(", "));
            log.info("Member {} books: {}", member.getId(), bookList);
        }
    }

    @Transactional
    public void checkBorrowingLimit(Long memberId) {
        Member member = getMemberById(memberId);
        if (member.getBorrowedBooks().size() >= MAX_BORROWING_LIMIT) {
            log.warn("Cannot borrow book: Member borrowing limit reached");
            throw new BorrowingLimitExceededException(memberId, member.getBorrowedBooks().size(), MAX_BORROWING_LIMIT);
        }
    }

    @Transactional
    public void addBorrowedBook(Long memberId, Book book) {
        Member member = getMemberById(memberId);
        member.getBorrowedBooks().add(book);
        memberRepository.save(member);
        log.info("Book \"{}\" borrowed by member {}", book.getTitle(), member.getId());
    }

    @Transactional
    public Book removeBorrowedBook(Long memberId, Long bookId) {
        Member member = getMemberById(memberId);

        // match by ID.
        Book bookToReturn = null;
        for (Book b : member.getBorrowedBooks()) {
            if (b.getId().equals(bookId)) {
                bookToReturn = b;
                break;
            }
        }

        if (bookToReturn == null) {
            log.warn("Cannot return book: Member {} does not have book {}", memberId, bookId);
            throw new com.dhyeyvachhani.library_management.exception.BookNotBorrowedException(memberId, bookId);
        }

        member.getBorrowedBooks().remove(bookToReturn);
        memberRepository.save(member);

        log.info("Book \"{}\" returned by member {}", bookToReturn.getTitle(), member.getId());
        return bookToReturn;
    }

}
