package org.example.ra.service.impl;

import org.example.ra.dto.BookStatistic;
import org.example.ra.model.Book;
import org.example.ra.model.Member;
import org.example.ra.repo.MemberRepository;
import org.example.ra.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MemberServiceImpl implements MemberService {
    @Autowired
    private MemberRepository memberRepository;

    public Page<Member> getAllMembers(int page, int size) {
        return memberRepository.findAll(PageRequest.of(page, size));
    }

    public Page<Member> getMembersByFirstName(String name, int page, int size) {
        return memberRepository.findMembersByFirstNameContainingIgnoreCase(name,PageRequest.of(page,size));
    }

    public Member getMemberById(Long id) {
        return memberRepository.findById(id).orElseThrow(()->new RuntimeException("<UNK>"));
    }


    public void deleteMemberById(Long id) {
        if(memberRepository.existsById(id)){
            memberRepository.deleteById(id);
        }
    }


    public Member createMember(Member member) {
        return memberRepository.save(member);
    }

    public Member updateMember(Member member) {
        Member member1 = getMemberById(member.getId());
        member1.setFirstName(member.getFirstName());
        member1.setLastName(member.getLastName());
        member1.setEmail(member.getEmail());
        member1.setPhone(member.getPhone());
        return memberRepository.save(member1);
    }

    public List<BookStatistic> getMostBorrowBookMember(){
        List<Object[]> result = memberRepository.getBorrowCountMember();
        return result.stream().map(r-> new BookStatistic((Book) r[0],(Long) r[1])).collect(Collectors.toList());
    }
}
