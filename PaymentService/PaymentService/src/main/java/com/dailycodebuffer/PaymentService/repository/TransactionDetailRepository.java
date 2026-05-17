package com.dailycodebuffer.PaymentService.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dailycodebuffer.PaymentService.entity.TransactionDetails;

import java.util.Optional;

@Repository
public interface TransactionDetailRepository extends JpaRepository<TransactionDetails, Long> {
    Optional<TransactionDetails> findByOrderId(long orderId);
}
