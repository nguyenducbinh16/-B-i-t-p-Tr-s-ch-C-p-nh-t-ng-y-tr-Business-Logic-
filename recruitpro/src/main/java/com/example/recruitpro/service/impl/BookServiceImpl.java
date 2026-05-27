package com.recruitpro.service.impl;

import com.recruitpro.dto.BookCreateDTO;
import com.recruitpro.dto.BookUpdateStockDTO;
import com.recruitpro.entity.Book;
import com.recruitpro.exception.ResourceNotFoundException;
import com.recruitpro.repository.BookRepository;
import com.recruitpro.service.BookService;
import com.recruitpro.util.FileUploadUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.IOException;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    @Transactional
    public Book createBook(BookCreateDTO dto) {
        try {
            String fileName = FileUploadUtil.saveFile(uploadDir, dto.getCoverImage());
            String coverUrl = "/uploads/" + fileName;

            Book book = new Book();
            book.setTitle(dto.getTitle());
            book.setAuthor(dto.getAuthor());
            book.setStock(dto.getStock());
            book.setCoverUrl(coverUrl);

            return bookRepository.save(book);
        } catch (IOException e) {
            throw new RuntimeException("Không thể lưu file ảnh: " + e.getMessage(), e);
        }
    }

    @Override
    @Transactional
    public Book updateStock(Long id, BookUpdateStockDTO dto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sách", id));

        book.setStock(dto.getStock());
        return bookRepository.save(book);
    }

    // ========== THÊM METHOD GET BOOK ==========
    @Override
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Sách", id));
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }
    // ===========================================
}