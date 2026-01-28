package com.dhyeyvachhani.library_management.controller;

import com.dhyeyvachhani.library_management.model.Member;
import com.dhyeyvachhani.library_management.model.Member;
import com.dhyeyvachhani.library_management.service.BookService;
import com.dhyeyvachhani.library_management.service.MemberService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;
    private final BookService bookService;

    public MemberController(MemberService memberService, BookService bookService) {
        this.memberService = memberService;
        this.bookService = bookService;
    }

    @PostMapping
    public void registerMember(@RequestBody Member member) {
        memberService.registerMember(member.getName());
    }

    @GetMapping("/{id}/books")
    public void displayMemberBooks(@PathVariable Long id) {
        memberService.displayMemberBooks(id);
    }

    @PostMapping("/{memberId}/borrow/{bookId}")
    public void borrowBook(@PathVariable Long memberId, @PathVariable Long bookId) {
        bookService.borrowBook(memberId, bookId);
    }

    @PostMapping("/{memberId}/return/{bookId}")
    public void returnBook(@PathVariable Long memberId, @PathVariable Long bookId) {
        bookService.returnBook(memberId, bookId);
    }
}
