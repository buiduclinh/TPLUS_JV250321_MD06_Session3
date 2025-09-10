package org.example.ra.repo;


import org.example.ra.model.Borrow;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

@Service
public interface BorrowRepository extends JpaRepository<Borrow, Long> {
    Page<Borrow> findByMemberId(Long memberId, Pageable pageable);
}
