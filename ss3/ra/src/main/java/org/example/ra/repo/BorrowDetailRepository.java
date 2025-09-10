package org.example.ra.repo;

import org.example.ra.model.BorrowDetail;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowDetailRepository extends JpaRepository<BorrowDetail, Long> {
    Page<BorrowDetail> findBorrowDetailsByBorrow_Id(Long borrowId, Pageable pageable);
    @Query("SELECT b.id, COUNT(bd.quantity) AS borrowCount FROM Book b INNER JOIN BorrowDetail bd GROUP BY b.id ORDER BY borrowCount DESC")
    List<Object[]> getBorrowCount();
}
