package com.example.session10_btth2.service;

import com.example.session10_btth2.model.dto.PaymentRequest;
import com.example.session10_btth2.model.entity.Order;
import com.example.session10_btth2.model.entity.UserAccount;
import com.example.session10_btth2.repository.OrderRepository;
import com.example.session10_btth2.repository.UserAccountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {
    private final OrderRepository orderRepository;
    private final UserAccountRepository userAccountRepository;

    @Transactional
    public void processPayment(PaymentRequest request) {
        try {
            if (request.getAmount() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            Order order = orderRepository.findById(request.getOrderId()).orElse(null);
            if (order == null) {
                String msg = "Lỗi: Không tìm thấy đơn hàng " + request.getOrderId();
                log.warn(msg);
                throw new RuntimeException(msg);
            }

            if (!order.getUser().getId().equals(request.getUserId())) {
                String msg = "Lỗi: Đơn hàng không thuộc user " + request.getUserId();
                log.warn(msg);
                throw new RuntimeException(msg);
            }

            if ("PAID".equals(order.getStatus())) {
                String msg = "Lỗi: Đơn hàng đã thanh toán";
                log.warn(msg);
                throw new RuntimeException(msg);
            }

            UserAccount account = userAccountRepository.findByUserId(request.getUserId()).orElse(null);
            if (account == null) {
                String msg = "Lỗi: Không thấy tài khoản user " + request.getUserId();
                log.warn(msg);
                throw new RuntimeException(msg);
            }

            if (account.getBalance() < request.getAmount()) {
                String msg = "Lỗi: Tài khoản không đủ tiền";
                log.warn(msg);
                throw new RuntimeException(msg);
            }

            account.setBalance(account.getBalance() - request.getAmount());
            userAccountRepository.save(account);

            order.setStatus("PAID");
            orderRepository.save(order);

            log.info("Thanh toán thành công: Order {}, User {}, Số tiền {}",
                    request.getOrderId(), request.getUserId(), request.getAmount());

        } catch (RuntimeException e) {
            if ("Đứt kết nối DB".equals(e.getMessage())) {
                log.error("HỆ THỐNG: {}", e.getMessage(), e);
            }
            throw e;
        } catch (Exception e) {
            log.error("HỆ THỐNG: Lỗi không xác định", e);
            throw new RuntimeException("Lỗi hệ thống: " + e.getMessage());
        }
    }
}
