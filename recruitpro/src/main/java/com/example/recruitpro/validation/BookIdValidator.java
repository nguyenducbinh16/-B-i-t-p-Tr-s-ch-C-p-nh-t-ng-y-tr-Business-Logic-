package com.recruitpro.validation;

import com.recruitpro.repository.BookRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BookIdValidator implements ConstraintValidator<ExistingBookId, Long> {

    @Autowired
    private BookRepository bookRepository;

    @Override
    public void initialize(ExistingBookId constraintAnnotation) {
        // Khởi tạo nếu cần, có thể để trống
    }

    @Override
    public boolean isValid(Long bookId, ConstraintValidatorContext context) {
        // Nếu bookId là null, không cần kiểm tra (để @NotNull xử lý)
        if (bookId == null) {
            return true;
        }

        // Kiểm tra sách có tồn tại trong database không
        return bookRepository.existsById(bookId);
    }
}