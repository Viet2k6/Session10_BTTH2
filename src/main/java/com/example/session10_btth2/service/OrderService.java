package com.example.session10_btth2.service;

import com.example.session10_btth2.model.dto.OrderRequest;
import com.example.session10_btth2.model.entity.Order;
import com.example.session10_btth2.model.entity.User;
import com.example.session10_btth2.repository.OrderRepository;
import com.example.session10_btth2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public Order createOrder(OrderRequest request) {
        User user = userRepository.findById(request.getUserId()).orElse(null);
        if (user == null) {
            log.warn("Lỗi: Không tìm thấy user id {}", request.getUserId());
            throw new RuntimeException("User không tồn tại");
        }
        Order order = Order.builder()
                .user(user)
                .totalAmount(request.getTotalAmount())
                .status("PENDING")
                .build();
        Order savedOrder = orderRepository.save(order);
        log.info("Tạo order thành công cho user {}", user.getUsername());
        return savedOrder;
    }
}
