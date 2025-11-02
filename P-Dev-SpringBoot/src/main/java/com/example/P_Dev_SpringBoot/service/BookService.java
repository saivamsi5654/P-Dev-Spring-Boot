package com.example.P_Dev_SpringBoot.service;


import com.example.P_Dev_SpringBoot.model.Book;
import com.example.P_Dev_SpringBoot.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    @Autowired
    Book book;

    @Autowired
    BookRepository bookRepository;

    public String addBook(Book book) {
        bookRepository.save(book);
        return "Book Added..";
    }

    public Object getBook(int id) {
        return bookRepository.findById(id);
    }
}
