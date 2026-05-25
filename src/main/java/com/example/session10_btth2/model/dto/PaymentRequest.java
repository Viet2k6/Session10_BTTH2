package com.example.session10_btth2.model.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class PaymentRequest {
    private Long orderId;
    private Long userId;
    private Double amount;
}
