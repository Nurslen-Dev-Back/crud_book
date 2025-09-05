package com.example.First_Projekt.controllers;

import com.example.First_Projekt.dtos.CreateBookDTO;
import com.example.First_Projekt.models.Book;
import com.example.First_Projekt.services.bookserviceimpl.BookserviceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/book")
public class BookController {
    private final BookserviceImpl bookservice;
    @Autowired
    public BookController(BookserviceImpl bookservice) {
        this.bookservice = bookservice;
    }
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = bookservice.getAllBooks();
        return new ResponseEntity<>(books, HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Book> getAllBooksById(@PathVariable Long id) {
        Book book = bookservice.getBookById(id);
        return new ResponseEntity<>(book, HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<Book> createBook(@RequestBody CreateBookDTO createBookDTO) {
        Book book = bookservice.createBook(createBookDTO);
        return new ResponseEntity<>(book, HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
        public ResponseEntity<Book> deleteBookById(@PathVariable Long id) {
            Book deleteBook =  bookservice.deleteBookById(id);
            return new ResponseEntity<>(deleteBook, HttpStatus.OK);
        }
    @PutMapping("/api/book{id}")
        public ResponseEntity<Book> updateBookById(@PathVariable Long id, @RequestBody Book book) {
        Book update = bookservice.updateBook(id, book);
        return new ResponseEntity<>(update, HttpStatus.OK);
    }

}
