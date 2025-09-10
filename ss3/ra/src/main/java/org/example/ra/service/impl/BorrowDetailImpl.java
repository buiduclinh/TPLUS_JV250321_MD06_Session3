package org.example.ra.service.impl;

import org.example.ra.dto.BookStatistic;
import org.example.ra.model.Book;
import org.example.ra.model.Borrow;
import org.example.ra.model.BorrowDetail;
import org.example.ra.repo.BorrowDetailRepository;
import org.example.ra.service.BookService;
import org.example.ra.service.BorrowDetailService;
import org.example.ra.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BorrowDetailImpl implements BorrowDetailService {
    @Autowired
    private BorrowDetailRepository borrowDetailRepository;

    @Autowired
    private BorrowService borrowService;

    @Autowired
    private BookService bookService;

    public Page<BorrowDetail> getBorrowDetailsByBorrowId(Long borrowId ,int page, int size) {
        return borrowDetailRepository.findBorrowDetailsByBorrow_Id(borrowId, PageRequest.of(page,size));
    }

    public BorrowDetail createBorrowDetail(BorrowDetail borrowDetail, Long borrowId, Long bookId, Integer quantity){
        Borrow borrow = borrowService.getBorrowById(borrowId);
        Book book = bookService.getBookById(bookId);
        borrowDetail.setBook(book);
        borrowDetail.setBorrow(borrow);
        borrowDetail.setQuantity(quantity);
        return borrowDetailRepository.save(borrowDetail);
    }

    public List<BookStatistic> getMostBorrowBook(){
        List<Object[]> result = borrowDetailRepository.getBorrowCount();
        return result.stream().map(r-> new BookStatistic((Book) r[0],(Long) r[1])).collect(Collectors.toList());
    }
}
