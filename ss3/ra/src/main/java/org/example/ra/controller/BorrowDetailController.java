package org.example.ra.controller;

import org.example.ra.dto.BookStatistic;
import org.example.ra.model.BorrowDetail;
import org.example.ra.repo.BorrowDetailRepository;
import org.example.ra.service.BorrowDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/borrowDetail")
public class BorrowDetailController {
    @Autowired
    private BorrowDetailService borrowDetailService;


    @GetMapping("/searchByBorrowId")
    public ResponseEntity<Page<BorrowDetail>> getBorrowDetailByBorrowId(Long borrowId ,int page, int size) {
        return ResponseEntity.ok(borrowDetailService.getBorrowDetailsByBorrowId(borrowId, page, size));
    }

    @PostMapping
    public ResponseEntity<BorrowDetail> createBorrowDetail(@RequestParam Long borrowId,@RequestParam Long bookId,@RequestParam Integer quantity,@RequestBody BorrowDetail borrowDetail){
        return ResponseEntity.ok(borrowDetailService.createBorrowDetail(borrowDetail,borrowId,bookId,quantity));
    }

    @GetMapping("/mostBorrowBook")
    public ResponseEntity<List<BookStatistic>> getMostBorrowBook(){
        return ResponseEntity.ok(borrowDetailService.getMostBorrowBook());
    }
}
