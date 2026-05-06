package com.jiraws.library.book.service;

import com.jiraws.library.book.model.exception.BookCreationException;
import com.jiraws.library.book.persistence.BookRepository;
import com.jiraws.library.book.model.BookEntity;
import org.springframework.stereotype.Service;

import java.time.Year;

@Service
public class BookService {

    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public BookEntity createBook(String isbn, String bookName, Integer bookPage, Integer year, String description) throws BookCreationException {

        // vérification ISBN null ou vide
        if (isbn == null || isbn.isBlank()) {
            throw new BookCreationException("l'isbn d'un livre ne peut pas être null ou vide");
        }

        // validation ISBN-13
        if (!BookService.isValidIsbn13(isbn)) {
            throw new BookCreationException("l'isbn d'un livre doit être valide");
        }

        // vérification nom du livre
        if (bookName == null || bookName.isBlank()) {
            //return "le livre ne peut pas être null ou vide !";
            throw new BookCreationException("le nom du livre ne peut pas être null ou vide");
        }

        // vérification nombre de pages
        if (bookPage == null || bookPage <= 0) {
            throw new BookCreationException("le nombre de page ne peut pas être <= 0");
        }

        // vérification année
        if (year == null || year > Year.now().getValue()) {
            throw new BookCreationException("l'année de parution ne peut pas être postérieure à l'année actuelle");
        }

        // vérifie si le livre existe déjà
        BookEntity existingBook = bookRepository.findByIsbn(isbn);
        //BookEntity existingBook = bookRepository.findByNameAndPage(bookName, bookPage);

        if (existingBook != null) {
            throw new BookCreationException("le livre existe déjà !");
        }

        // création du livre
        BookEntity newBook = BookEntity.builder()
                .isbn(isbn)
                .name(bookName)
                .page(bookPage)
                .year(year)
                .description(description)
                .build();

        // sauvegarde
        bookRepository.save(newBook);

        return newBook;
    }

    public static void main(String[] args) {
        System.out.println(isValidIsbn13(""));
    }

    public static boolean isValidIsbn13(String rawIsbn) {
        if (rawIsbn == null) {
            return false;
        }

        String isbn = rawIsbn.replaceAll("[\\s-]", "");

        if (!isbn.matches("\\d{13}")) {
            return false;
        }

        return true;

        //int sum = 0;
        //for (int i = 0; i < 12; i++) {
        //    int digit = isbn.charAt(i) - '0';

        //    if (i % 2 == 0) {
        //        sum += digit;
        //    } else {
        //        sum += 3 * digit;
        //    }
        //}

        //int checkDigit = (10 - (sum % 10)) % 10;

        //int lastDigit = isbn.charAt(12) - '0';

        //return checkDigit == lastDigit;
    }

}