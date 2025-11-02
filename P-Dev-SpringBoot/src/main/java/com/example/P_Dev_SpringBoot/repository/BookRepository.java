package com.example.P_Dev_SpringBoot.repository;

import com.example.P_Dev_SpringBoot.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Integer> {
}
