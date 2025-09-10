package org.example.ra.service.impl;

import jakarta.persistence.EntityNotFoundException;
import org.example.ra.model.Borrow;
import org.example.ra.model.Member;
import org.example.ra.repo.BorrowRepository;

import org.example.ra.service.BorrowService;
import org.example.ra.service.MemberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BorrowServiceImpl implements BorrowService {
    @Autowired
    private BorrowRepository borrowRepository;

    @Autowired
    private MemberService memberService;

    public Page<Borrow> borrowList(int page, int size){
        return borrowRepository.findAll(PageRequest.of(page, size));
    }

    public Page<Borrow> getBorrowByMember(Long memberId, int page, int size){
        return borrowRepository.findByMemberId(memberId,PageRequest.of(page,size));
    }

    public Borrow createBorrow(Long memberId,Borrow borrow){
        Member member = memberService.getMemberById(memberId);
        borrow.setMember(member);
        return borrowRepository.save(borrow);
    }

    public Borrow getBorrowById(Long id){
        return borrowRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Borrow not found"));
    }

    public Borrow returnBook(Long borrowId){
        Borrow borrow = getBorrowById(borrowId);
        borrow.setReturnDate(LocalDateTime.now());
        return borrow;
    }
}
