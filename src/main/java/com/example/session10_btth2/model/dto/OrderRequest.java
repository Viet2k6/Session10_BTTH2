package com.example.session10_btth2.model.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class OrderRequest {
    private Long userId;
    private Double totalAmount;
}
