package com.recruitpro.exception;

import com.recruitpro.dto.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // ========== XỬ LÝ RESOURCE NOT FOUND (404) ==========
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {
        ErrorResponse errorResponse = new ErrorResponse(
                "NOT_FOUND",
                ex.getMessage()
        );

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    // ========== XỬ LÝ VALIDATION (400) ==========
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationExceptions(
            MethodArgumentNotValidException ex) {

        // Gom tất cả lỗi validation thành 1 chuỗi
        StringBuilder errorMessage = new StringBuilder();
        ex.getBindingResult().getFieldErrors().forEach(error -> {
            errorMessage.append(error.getField())
                    .append(": ")
                    .append(error.getDefaultMessage())
                    .append("; ");
        });

        // Xóa dấu "; " ở cuối
        String message = errorMessage.toString();
        if (message.endsWith("; ")) {
            message = message.substring(0, message.length() - 2);
        }

        ErrorResponse errorResponse = new ErrorResponse(
                "VALIDATION_FAILED",
                message
        );

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    // ========== XỬ LÝ RUNTIME EXCEPTION (409, 400) ==========
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntimeException(RuntimeException ex) {
        HttpStatus status = HttpStatus.BAD_REQUEST;

        // Kiểm tra nếu là lỗi trùng email
        if (ex.getMessage() != null && ex.getMessage().contains("Email")) {
            status = HttpStatus.CONFLICT;
        }

        // Kiểm tra nếu là lỗi upload file
        if (ex.getMessage() != null && ex.getMessage().contains("file ảnh")) {
            status = HttpStatus.BAD_REQUEST;
        }

        ErrorResponse errorResponse = new ErrorResponse(
                "ERROR",
                ex.getMessage()
        );

        return ResponseEntity.status(status).body(errorResponse);
    }

    // ========== XỬ LÝ EXCEPTION TỔNG QUÁT (500) ==========
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGenericException(Exception ex) {
        // Log lỗi chi tiết cho developer
        System.err.println("=== LỖI HỆ THỐNG ===");
        System.err.println("Message: " + ex.getMessage());
        System.err.println("Stack trace:");
        ex.printStackTrace();

        ErrorResponse errorResponse = new ErrorResponse(
                "INTERNAL_SERVER_ERROR",
                "Đã xảy ra lỗi hệ thống. Vui lòng thử lại sau."
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}