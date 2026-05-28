package org.example.ss13thuchanh.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ss13thuchanh.entity.Book;
import org.example.ss13thuchanh.exception.BookNotFoundException;
import org.example.ss13thuchanh.reponsitory.BookReponsitory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookService {

    private final BookReponsitory bookRepository;

    public List<Book> getAllBooks() {

        log.debug("Request lấy danh sách");

        List<Book> books = bookRepository.findAll();

        log.info("Lấy danh sách thành công");

        return books;
    }

    public Book getBookById(Long id) {

        log.debug("Request lấy sách id = {}", id);

        Book book = bookRepository.findById(id)
                .orElseThrow(() ->
                        new BookNotFoundException("Không tìm thấy sách với id = " + id));

        log.info("Lấy sách thành công");

        return book;
    }

    public Book createBook(Book book) {

        log.debug("Request thêm sách: {}", book);

        Book savedBook = bookRepository.save(book);

        log.info("Thêm sách thành công");

        return savedBook;
    }

    public Book updateBook(Long id, Book newBook) {

        log.debug("Request cập nhật sách id = {}", id);

        Book book = getBookById(id);

        book.setTitle(newBook.getTitle());
        book.setAuthor(newBook.getAuthor());
        book.setCategory(newBook.getCategory());
        book.setQuantity(newBook.getQuantity());

        Book updatedBook = bookRepository.save(book);

        log.info("Cập nhật thành công");

        return updatedBook;
    }

    public Book updateQuantity(Long id, Integer quantity) {

        log.debug("Request cập nhật quantity id = {}", id);

        Book book = getBookById(id);

        book.setQuantity(quantity);

        Book updatedBook = bookRepository.save(book);

        log.info("Cập nhật quantity thành công");

        return updatedBook;
    }

    public void deleteBook(Long id) {

        log.debug("Request xóa sách id = {}", id);

        Book book = getBookById(id);

        bookRepository.delete(book);

        log.info("Xóa sách thành công");
    }
}