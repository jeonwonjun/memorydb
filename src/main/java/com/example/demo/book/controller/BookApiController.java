package com.example.demo.book.controller;

import com.example.demo.book.entity.BookEntity;
import com.example.demo.book.service.BookService;
import com.example.demo.user.model.UserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BookApiController {

    @Autowired
    private BookService bookService;

    @PutMapping("")
    public BookEntity create(
            @RequestBody BookEntity bookEntity
    ){
        return bookService.create(bookEntity);
    }

    @GetMapping("/all")
    public List<BookEntity> findAll(){
        return bookService.findAll();
    }

    // delete
    @DeleteMapping("/id/{id}")
    public void delete(@PathVariable Long id) {
        bookService.delete(id);
    }

    // findById id -> path variable
    @GetMapping("/id/{id}")
    public BookEntity findOne(@PathVariable Long id) {
        var response = bookService.findById(id);
        return response.get();
    }
}
