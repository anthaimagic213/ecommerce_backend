
package com.electronics.shop.ecommerce_backend.service;

import com.electronics.shop.ecommerce_backend.dto.request.LoginRequest;
import com.electronics.shop.ecommerce_backend.dto.request.RegisterRequest;
import com.electronics.shop.ecommerce_backend.entity.User;
import com.electronics.shop.ecommerce_backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;


@Service
//@RequiredArgsConstructor // Nó s? t? t?o Constructor ?? truy?n userRepository và passwordEncoder vào
public class AuthService {

    private final UserRepository userRepository; // B?t bu?c ph?i có final
    private final PasswordEncoder passwordEncoder; // B?t bu?c ph?i có final

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String register(RegisterRequest request) {
        // Ki?m tra trùng username
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return "L?i: Username ?ã t?n t?i!";
        }

        // T?o user m?i t? request
        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword())); // Mã hóa
        user.setNickname(request.getNickname());
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());

        userRepository.save(user);
        return "??ng ký thành công!";
    }

    public String login(LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("User không t?n t?i"));

        if (passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            return "??ng nh?p thành công! Chào " + user.getNickname();
        }
        return "Sai m?t kh?u!";
    }
}