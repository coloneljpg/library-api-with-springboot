package com.jiraws.library.book.controllers;

import com.jiraws.library.book.model.BookEntity;
import com.jiraws.library.book.model.exception.BookCreationException;
import com.jiraws.library.book.service.BookService;
import com.jiraws.library.dto.BookDTO;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/book")
public class BookRestController {

    private final BookService bookService;

    public BookRestController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public String get(@RequestParam String bookName, @RequestParam Integer bookPage) {

       // log.info(bookName);
        //log.info(String.valueOf(bookPage));

        //String response = bookService.createBook(bookName, bookPage);

        //return response;

        return "ok Get";
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookDTO.PostOuput post(@Valid @RequestBody BookDTO.PostInput input)  throws BookCreationException   {

        log.info(input.getBookIsbn());
        log.info(input.getBookName());
        log.info(String.valueOf(input.getBookPage()));
        log.info(String.valueOf(input.getBookYear()));
        log.info(input.getBookDescription());

        BookEntity newBook = bookService.createBook(input.getBookIsbn(),input.getBookName(), input.getBookPage(),input.getBookYear() ,input.getBookDescription());

         return BookDTO.PostOuput.builder()
                 .bookId(newBook.getId())
                 .bookIsbn(newBook.getIsbn())
                 .bookName(newBook.getName())
                 .bookPage(newBook.getPage ())
                 .bookYear(newBook.getYear())
                 .bookDescription(newBook.getDescription())
                 .build();
    }
}
