package org.example.ra.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "borrowDetail")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class BorrowDetail {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "borrow_id")
    private Borrow borrow;
    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;
    private int quantity;
}
