package com.example.__nguyentrungthanh.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // 1. Cấu hình mã hóa mật khẩu Bcrypt
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // 2. Cấu hình phân quyền (Authorization)
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(authorize -> authorize
                        // Chỉ ADMIN mới được thêm, sửa, xóa
                        .requestMatchers("/products/add", "/products/edit/**", "/products/delete/**", "/products/save").hasRole("ADMIN")
                        // Cả USER và ADMIN đều được xem danh sách
                        .requestMatchers("/products").hasAnyRole("USER", "ADMIN")
                        // Các request còn lại phải đăng nhập
                        .requestMatchers("/register").permitAll()
                        .anyRequest().authenticated()
                )
                // Kích hoạt form đăng nhập mặc định của Spring
                .formLogin(withDefaults())
                .logout(withDefaults());

        return http.build();
    }
}