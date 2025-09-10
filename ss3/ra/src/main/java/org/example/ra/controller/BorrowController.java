package org.example.ra.controller;

import org.example.ra.model.Borrow;
import org.example.ra.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/borrow")
public class BorrowController {
    @Autowired
    private BorrowService borrowService;

    @GetMapping
    public ResponseEntity<Page<Borrow>> borrowList(int page, int size){
        return ResponseEntity.ok(borrowService.borrowList(page, size));
    }

    @GetMapping("/searchBorrowMember")
    public ResponseEntity<Page<Borrow>> getBorrowByMember(Long memberId, int page, int size){
        return ResponseEntity.ok(borrowService.getBorrowByMember(memberId, page, size));
    }

    @PostMapping
    public ResponseEntity<Borrow> borrow(@RequestParam Long memberId,@RequestBody Borrow borrow){
        return ResponseEntity.ok(borrowService.createBorrow(memberId,borrow));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Borrow> updateBorrow(@PathVariable Long id, @RequestBody Borrow borrow){
        borrow.setId(id);
        return ResponseEntity.ok(borrowService.returnBook(id));
    }

}
