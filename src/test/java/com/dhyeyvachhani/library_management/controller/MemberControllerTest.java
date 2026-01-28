package com.dhyeyvachhani.library_management.controller;

import com.dhyeyvachhani.library_management.model.Member;
import com.dhyeyvachhani.library_management.service.BookService;
import com.dhyeyvachhani.library_management.service.MemberService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MemberControllerTest {

    @Mock
    private MemberService memberService;

    @Mock
    private BookService bookService;

    @InjectMocks
    private MemberController memberController;

    private Member testMember;

    @BeforeEach
    void setUp() {
        testMember = new Member("Test Member");
        testMember.setId(1L);
    }

    @Test
    void testRegisterMember() {
        memberController.registerMember(testMember);

        verify(memberService, times(1)).registerMember("Test Member");
    }

    @Test
    void testRegisterMember_WithDifferentName() {
        Member member = new Member("John Doe");
        memberController.registerMember(member);

        verify(memberService, times(1)).registerMember("John Doe");
    }

    @Test
    void testDisplayMemberBooks() {
        Long memberId = 1L;
        memberController.displayMemberBooks(memberId);

        verify(memberService, times(1)).displayMemberBooks(memberId);
    }

    @Test
    void testDisplayMemberBooks_WithDifferentId() {
        Long memberId = 99L;
        memberController.displayMemberBooks(memberId);

        verify(memberService, times(1)).displayMemberBooks(memberId);
    }

    @Test
    void testBorrowBook() {
        Long memberId = 1L;
        Long bookId = 2L;
        memberController.borrowBook(memberId, bookId);

        verify(bookService, times(1)).borrowBook(memberId, bookId);
    }

    @Test
    void testBorrowBook_WithDifferentIds() {
        Long memberId = 5L;
        Long bookId = 10L;
        memberController.borrowBook(memberId, bookId);

        verify(bookService, times(1)).borrowBook(memberId, bookId);
    }

    @Test
    void testReturnBook() {
        Long memberId = 1L;
        Long bookId = 2L;
        memberController.returnBook(memberId, bookId);

        verify(bookService, times(1)).returnBook(memberId, bookId);
    }

    @Test
    void testReturnBook_WithDifferentIds() {
        Long memberId = 5L;
        Long bookId = 10L;
        memberController.returnBook(memberId, bookId);

        verify(bookService, times(1)).returnBook(memberId, bookId);
    }
}
