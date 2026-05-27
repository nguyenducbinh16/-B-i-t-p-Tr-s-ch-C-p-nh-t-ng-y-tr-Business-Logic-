package com.recruitpro.service;

import com.recruitpro.dto.BookCreateDTO;
import com.recruitpro.entity.Book;

public interface BookService {
    Book createBook(BookCreateDTO dto);
    Book updateStock(Long id, BookUpdateStockDTO dto);

    Book getBookById(Long id);
    List<Book> getAllBooks();
    BorrowTicket returnBook(Long ticketId);
}