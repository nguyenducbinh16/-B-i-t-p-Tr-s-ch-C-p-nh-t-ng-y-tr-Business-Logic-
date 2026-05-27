package com.recruitpro.service.impl;

import com.recruitpro.dto.BorrowCreateDTO;
import com.recruitpro.entity.Borrow;
import com.recruitpro.repository.BorrowRepository;
import com.recruitpro.service.BorrowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BorrowServiceImpl implements BorrowService {

    @Autowired
    private BorrowRepository borrowRepository;

    @Override
    public Borrow createBorrow(BorrowCreateDTO dto) {
        // LƯU Ý: Code ở đây sẽ KHÔNG BAO GIỜ chạy nếu bookId không tồn tại
        // Vì validation đã chặn từ tầng Controller

        Borrow borrow = new Borrow();
        borrow.setUsername(dto.getUsername());
        borrow.setBookId(dto.getBookId());

        return borrowRepository.save(borrow);
    }
    @Override
    @Transactional
    public BorrowTicket returnBook(Long ticketId) {
        // Logic 1: Tìm phiếu mượn, nếu không thấy -> ResourceNotFoundException
        BorrowTicket borrowTicket = borrowRepository.findById(ticketId)
                .orElseThrow(() -> new ResourceNotFoundException("Phiếu mượn", ticketId));

        // Logic 2: Kiểm tra status, nếu đã RETURNED -> BookAlreadyReturnedException
        if (borrowTicket.getStatus() == BorrowStatus.RETURNED) {
            throw new BookAlreadyReturnedException(ticketId);
        }

        // Logic 3: Cập nhật returnDate và status
        borrowTicket.setReturnDate(LocalDate.now());
        borrowTicket.setStatus(BorrowStatus.RETURNED);

        // Logic 4: Tăng số lượng tồn kho của sách lên 1
        bookRepository.findById(borrowTicket.getBookId()).ifPresent(book -> {
            book.setStock(book.getStock() + 1);
            bookRepository.save(book);
        });

        // Lưu lại phiếu mượn
        return borrowRepository.save(borrowTicket);
    }
}