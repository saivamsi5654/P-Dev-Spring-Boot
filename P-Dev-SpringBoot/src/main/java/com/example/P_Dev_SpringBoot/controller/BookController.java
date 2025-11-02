package com.example.P_Dev_SpringBoot.controller;


import com.example.P_Dev_SpringBoot.model.Book;
import com.example.P_Dev_SpringBoot.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping("/books/create")
    public String createBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    @GetMapping("/books/{id}")
    public @ResponseBody Object getBook(@PathVariable int id) {
        return bookService.getBook(id);
    }
}
