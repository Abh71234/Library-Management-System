package com.example.demo.service;


import com.example.demo.model.Book;
import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.repository.BookRepository;
import com.example.demo.repository.UserRepository;

import java.util.List;

@Service
public class BookService {
    @Autowired
    private BookRepository bookRepository;
    @Autowired
    private UserRepository userRepository;

    public List<Book> findAll()
    {
        return bookRepository.findAll();
    }

    public Book findByID(long id)
    {
        return bookRepository.findById(id).orElse(null);
    }

    public void save(Book book)
    {
        bookRepository.save(book);
    }

    public void delete(long id)
    {
            bookRepository.deleteById(id);
    }

    public void assign(long bookId, long userId)
    {
        Book book=findByID(bookId);

        User user=userRepository.findById(userId).orElse(null);

        if(book!=null && !book.isBorrowed() && user!=null)
        {
                book.setBorrower(user);
                book.setBorrowed(true);
                bookRepository.save(book);
        }
    }

    public void returnBack(long bookId, long userId)
    {
        Book book = findByID(bookId);
        User user= userRepository.findById(userId).orElse(null);
        if(book!=null && book.isBorrowed() && user!=null)
        {
            book.setBorrower(null);
            book.setBorrowed(false);
        }
    }
}
