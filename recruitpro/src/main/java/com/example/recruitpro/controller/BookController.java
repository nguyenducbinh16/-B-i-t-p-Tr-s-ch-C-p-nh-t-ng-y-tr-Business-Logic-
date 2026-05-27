package com.recruitpro.controller;

import com.recruitpro.dto.ApiResponse;
import com.recruitpro.dto.BookCreateDTO;
import com.recruitpro.entity.Book;
import com.recruitpro.service.BookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<ApiResponse<Book>> createBook(@Valid @ModelAttribute BookCreateDTO dto) {
        Book savedBook = bookService.createBook(dto);

        ApiResponse<Book> response = new ApiResponse<>(
                "SUCCESS",
                "Thêm sách thành công!",
                savedBook
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @PatchMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Book>> updateBookStock(
            @PathVariable Long id,
            @Valid @RequestBody BookUpdateStockDTO dto) {

        Book updatedBook = bookService.updateStock(id, dto);

        ApiResponse<Book> response = new ApiResponse<>(
                "SUCCESS",
                "Cập nhật số lượng tồn thành công!",
                updatedBook
        );

        return ResponseEntity.ok(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Book>> getBookById(@PathVariable Long id) {
        Book book = bookService.getBookById(id);

        ApiResponse<Book> response = new ApiResponse<>(
                "SUCCESS",
                "Lấy thông tin sách thành công!",
                book
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Book>>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();

        ApiResponse<List<Book>> response = new ApiResponse<>(
                "SUCCESS",
                "Lấy danh sách sách thành công!",
                books
        );

        return ResponseEntity.ok(response);
    }
    @PatchMapping("/{id}/return")
    public ResponseEntity<ApiResponse<BorrowTicket>> returnBook(@PathVariable Long id) {
        BorrowTicket returnedTicket = borrowService.returnBook(id);

        ApiResponse<BorrowTicket> response = new ApiResponse<>(
                "SUCCESS",
                "Trả sách thành công!",
                returnedTicket
        );

        return ResponseEntity.ok(response);
    }
}