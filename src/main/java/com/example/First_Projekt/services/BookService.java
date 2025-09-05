package com.example.First_Projekt.services;

import com.example.First_Projekt.dtos.CreateBookDTO;
import com.example.First_Projekt.models.Book;

import java.util.List;

public interface BookService {
    List<Book> getAllBooks();
    Book getBookById(Long id);
    Book createBook(CreateBookDTO createBookDTO);
    Book deleteBookById(Long id);
    Book updateBook(Long id, Book book);

}
