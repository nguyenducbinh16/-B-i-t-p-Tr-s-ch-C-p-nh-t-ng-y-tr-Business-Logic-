package com.recruitpro.service;

import com.recruitpro.dto.BorrowCreateDTO;
import com.recruitpro.entity.Borrow;

public interface BorrowService {
    Borrow createBorrow(BorrowCreateDTO dto);
}