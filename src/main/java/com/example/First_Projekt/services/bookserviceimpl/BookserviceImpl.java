package com.example.First_Projekt.services.bookserviceimpl;

import com.example.First_Projekt.dtos.CreateBookDTO;
import com.example.First_Projekt.exeptions.NotFound;
import com.example.First_Projekt.repository.BookRepository;
import com.example.First_Projekt.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.First_Projekt.models.Book;

import java.util.List;
@Service
public class BookserviceImpl implements BookService {
    private final BookRepository bookRepository;

    @Autowired
    public BookserviceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElseThrow(() -> new NotFound("Book not found"));
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book createBook(CreateBookDTO createBookDTO) {
        Book newBook = new Book();
         newBook.setTitle(createBookDTO.getTitle());
         newBook.setAuthor(createBookDTO.getAuthor());
         newBook.setPrice(createBookDTO.getPrice());
         newBook.setGenre(createBookDTO.getGenre());
         newBook.setPage(createBookDTO.getPage());
        return bookRepository.save(newBook);
    }

    @Override
    public Book deleteBookById(Long id) {
        Book book = bookRepository.findById(id).orElseThrow(() -> new NotFound("Book not found"));
        bookRepository.delete(book);
        return book;
    }

    @Override
    public Book updateBook(Long id, Book book) {
       Book newBook = bookRepository.findById(book.getId()).orElseThrow(() -> new NotFound("Book not found"));
       newBook.setTitle(book.getTitle());
        newBook.setAuthor(book.getAuthor());
        newBook.setPrice(book.getPrice());
        newBook.setGenre(book.getGenre());
        newBook.setPage(book.getPage());
        return bookRepository.save(newBook);
    }


}