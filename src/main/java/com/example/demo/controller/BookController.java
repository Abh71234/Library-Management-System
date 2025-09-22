package com.example.demo.controller;

import com.example.demo.model.Book;
import com.example.demo.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;
    @GetMapping
    public List<Book> getBooks()
    {
        return bookService.findAll();
    }

    @GetMapping("/{id}")
    public  Book getBookById(@PathVariable long id)
    {
        return bookService.findByID(id);
    }

    @PostMapping
    public ResponseEntity<Void> addBook(@RequestBody Book book)
    {
        bookService.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateBook(@PathVariable long id, @RequestBody Book book)
    {
        Book existingBook = bookService.findByID(id);
        book.setId(id); // Set the ID from the path
        bookService.save(book);

        if(existingBook == null) {
            return ResponseEntity.status(HttpStatus.CREATED).build(); // 201 for created
        } else {
            return ResponseEntity.ok().build(); // 200 for updated
        }
    }

    @DeleteMapping("/{id}")
    public void removeBook(@PathVariable long id)
    {
        bookService.delete(id);
    }

    @PostMapping("{bookId}/borrow/{userId}")
    public void borrow(@PathVariable long bookId, @PathVariable long userId)
    {
        bookService.assign(bookId,userId);
    }

//    @PostMapping("{bookId}")
//    public void return(@PathVariable long )
}
