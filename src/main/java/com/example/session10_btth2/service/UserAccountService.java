package com.example.session10_btth2.service;

import com.example.session10_btth2.model.dto.UserAccountRequest;
import com.example.session10_btth2.model.entity.User;
import com.example.session10_btth2.model.entity.UserAccount;
import com.example.session10_btth2.repository.UserAccountRepository;
import com.example.session10_btth2.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserAccountService {
    private final UserAccountRepository userAccountRepository;
    private final UserRepository userRepository;

    public UserAccount createAccount(UserAccountRequest request) {
        User user = userRepository.findById(request.getUserId()).orElse(null);
        if (user == null) {
            log.warn("Lỗi: Không tìm thấy user id {}", request.getUserId());
            throw new RuntimeException("User không tồn tại");
        }
        UserAccount account = UserAccount.builder()
                .user(user)
                .balance(request.getBalance())
                .build();
        UserAccount savedAccount = userAccountRepository.save(account);
        log.info("Tạo account thành công cho user {}", user.getUsername());
        return savedAccount;
    }
}
