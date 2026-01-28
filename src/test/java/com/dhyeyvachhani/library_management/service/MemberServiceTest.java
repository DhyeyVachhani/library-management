package com.dhyeyvachhani.library_management.service;

import com.dhyeyvachhani.library_management.exception.ResourceNotFoundException;
import com.dhyeyvachhani.library_management.model.Book;
import com.dhyeyvachhani.library_management.model.Member;
import com.dhyeyvachhani.library_management.repository.MemberRepository;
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
class MemberServiceTest {

    @Mock
    private MemberRepository memberRepository;

    @InjectMocks
    private MemberService memberService;

    private Member testMember;

    @BeforeEach
    void setUp() {
        testMember = new Member("Test Member");
        testMember.setId(1L);
        testMember.setBorrowedBooks(new ArrayList<>());
    }

    @Test
    void testRegisterMember() {
        when(memberRepository.save(any(Member.class))).thenAnswer(invocation -> {
            Member member = invocation.getArgument(0);
            member.setId(1L);
            return member;
        });

        memberService.registerMember("John Doe");

        ArgumentCaptor<Member> memberCaptor = ArgumentCaptor.forClass(Member.class);
        verify(memberRepository, times(1)).save(memberCaptor.capture());
        Member savedMember = memberCaptor.getValue();
        assertEquals("John Doe", savedMember.getName());
        assertNotNull(savedMember.getBorrowedBooks());
    }

    @Test
    void testDisplayMemberBooks_WithBooks() {
        Book book1 = new Book("Book 1", "Author 1", 1);
        book1.setId(2L);
        Book book2 = new Book("Book 2", "Author 2", 1);
        book2.setId(3L);
        testMember.getBorrowedBooks().addAll(Arrays.asList(book1, book2));

        when(memberRepository.findById(1L)).thenReturn(Optional.of(testMember));

        memberService.displayMemberBooks(1L);

        verify(memberRepository, times(1)).findById(1L);
    }

    @Test
    void testDisplayMemberBooks_NoBooks() {
        when(memberRepository.findById(1L)).thenReturn(Optional.of(testMember));

        memberService.displayMemberBooks(1L);

        verify(memberRepository, times(1)).findById(1L);
    }

    @Test
    void testDisplayMemberBooks_MemberNotFound() {
        when(memberRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            memberService.displayMemberBooks(1L);
        });
    }
}
