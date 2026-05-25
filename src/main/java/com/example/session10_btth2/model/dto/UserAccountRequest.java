package com.example.session10_btth2.model.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class UserAccountRequest {
    private Long userId;
    private Double balance;
}
