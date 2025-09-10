package org.example.ra.controller;

import org.example.ra.dto.BookStatistic;
import org.example.ra.model.Member;
import org.example.ra.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class MemberController {
    @Autowired
    private MemberService memberService;

    @GetMapping
    public ResponseEntity<Page<Member>> getAllMembers(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(memberService.getAllMembers(page,size));
    }

    @GetMapping("/searchByMember")
    public ResponseEntity<Page<Member>> getAllMemberByName(@RequestParam String name, @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(memberService.getMembersByFirstName(name,page,size));
    }

    @PostMapping
    public ResponseEntity<Member> createMember(@RequestBody Member member) {
        return ResponseEntity.ok(memberService.createMember(member));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Member> updateMember(@PathVariable Long id,@RequestBody Member member) {
        member.setId(id);
        return ResponseEntity.ok(memberService.updateMember(member));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Member> deleteMember(@PathVariable Long id) {
        memberService.deleteMemberById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/mostBorrowBookMember")
    public ResponseEntity<List<BookStatistic>> getMostBorrowBookMember(){
        return ResponseEntity.ok(memberService.getMostBorrowBookMember());
    }
}
