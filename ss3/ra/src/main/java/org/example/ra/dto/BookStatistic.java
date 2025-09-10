package org.example.ra.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.ra.model.Book;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class BookStatistic {
    private Book book;
    private Long borrowCount;

}
