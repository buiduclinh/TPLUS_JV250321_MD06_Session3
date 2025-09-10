package org.example.ra.repo;

import org.example.ra.model.Member;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MemberRepository extends JpaRepository<Member,Long> {
    Page<Member> findMembersByFirstNameContainingIgnoreCase(String name, Pageable pageable);

    @Query("SELECT m.id, COUNT(bd.quantity) AS borrowCount FROM Book b INNER JOIN BorrowDetail bd INNER JOIN Borrow br INNER JOIN Member m GROUP BY m.id ORDER BY borrowCount DESC")
    List<Object[]> getBorrowCountMember();
}
