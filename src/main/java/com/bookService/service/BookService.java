package com.bookService.service;

import com.bookService.entity.BookEntity;
import com.bookService.repository.BookRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookService {

    @Autowired
    private BookRepository bookRepository;

    public BookEntity addBook(BookEntity book) {
        BookEntity newBook = bookRepository.save(book);
        return newBook;
    }

    public List<BookEntity> getAllBooks()
    {
        return bookRepository.findAll();
    }

    public BookEntity getBookById(int id) {
        Optional<BookEntity> book = bookRepository.findById(id);
        return book.orElse(null);
    }

    public void deletBookById(int id) {
        bookRepository.deleteById(id);
    }
}
