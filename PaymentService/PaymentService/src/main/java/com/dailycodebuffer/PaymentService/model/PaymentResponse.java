package com.dailycodebuffer.PaymentService.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PaymentResponse {

    private Long paymentId;
    private String status;
    private String paymentMode;
    private long  orderId;
    private long amount;
    private Instant paymentDate;

}
