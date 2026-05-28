package org.example.ss13thuchanh.reponsitory;

import org.example.ss13thuchanh.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookReponsitory extends JpaRepository<Book, Long> {
}