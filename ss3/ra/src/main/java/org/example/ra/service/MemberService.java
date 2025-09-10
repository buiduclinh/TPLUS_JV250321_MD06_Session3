package org.example.ra.service;

import org.example.ra.dto.BookStatistic;
import org.example.ra.model.Member;
import org.springframework.data.domain.Page;

import java.util.List;

public interface MemberService {
    Page<Member> getAllMembers(int page, int size);
    Page<Member> getMembersByFirstName(String name, int page, int size);
    Member getMemberById(Long id);
    void deleteMemberById(Long id);
    Member createMember(Member member);
    Member updateMember(Member member);
    List<BookStatistic> getMostBorrowBookMember();
}
