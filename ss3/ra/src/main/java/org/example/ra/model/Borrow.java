package org.example.ra.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDateTime;


@Entity
@Table(name = "borrow")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Borrow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @CreatedDate
    private LocalDateTime borrowDate;
    private LocalDateTime returnDate;
    @ManyToOne
    @JoinColumn(name = "member_id")
    private Member member;
}
