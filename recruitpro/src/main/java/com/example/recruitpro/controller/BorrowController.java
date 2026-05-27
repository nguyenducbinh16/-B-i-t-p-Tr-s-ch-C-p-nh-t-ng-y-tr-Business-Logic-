package com.recruitpro.controller;

import com.recruitpro.dto.ApiResponse;
import com.recruitpro.dto.BorrowCreateDTO;
import com.recruitpro.entity.Borrow;
import com.recruitpro.service.BorrowService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/borrows")
public class BorrowController {

    @Autowired
    private BorrowService borrowService;

    @PostMapping
    public ResponseEntity<ApiResponse<Borrow>> createBorrow(@Valid @RequestBody BorrowCreateDTO dto) {
        // LƯU Ý: Nếu bookId không tồn tại, code ở đây sẽ KHÔNG BAO GIỜ chạy
        // Validation sẽ chặn ngay từ đầu

        Borrow savedBorrow = borrowService.createBorrow(dto);

        ApiResponse<Borrow> response = new ApiResponse<>(
                "SUCCESS",
                "Tạo phiếu mượn thành công!",
                savedBorrow
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}