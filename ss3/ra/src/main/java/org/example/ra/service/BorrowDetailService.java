package org.example.ra.service;

import org.example.ra.dto.BookStatistic;
import org.example.ra.model.BorrowDetail;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface BorrowDetailService {
    Page<BorrowDetail> getBorrowDetailsByBorrowId(Long borrowId , int page, int size);
    BorrowDetail createBorrowDetail(BorrowDetail borrowDetail, Long borrowId, Long bookId, Integer quantity);
    List<BookStatistic> getMostBorrowBook();
}
