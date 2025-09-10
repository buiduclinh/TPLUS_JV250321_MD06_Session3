package org.example.ra.service;

import org.example.ra.model.Borrow;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BorrowService {
    Page<Borrow> borrowList(int page, int size);
    Page<Borrow> getBorrowByMember(Long memberId, int page, int size);
    Borrow createBorrow(Long memberId,Borrow borrow);
    Borrow getBorrowById(Long id);
    Borrow returnBook(Long borrowId);

}
