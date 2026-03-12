package com.example.__nguyentrungthanh.controller;

import com.example.__nguyentrungthanh.model.Account;
import com.example.__nguyentrungthanh.model.Role;
import com.example.__nguyentrungthanh.repository.AccountRepository;
import com.example.__nguyentrungthanh.repository.RoleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.HashSet;
import java.util.Set;

@Controller
public class RegisterController {

    @Autowired
    private AccountRepository accountRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Hiển thị form đăng ký
    @GetMapping("/register")
    public String showRegisterForm(Model model) {
        model.addAttribute("account", new Account());
        return "account/register";
    }
    // Thêm hàm này vào trong Controller
    @GetMapping("/")
    public String home() {
        return "redirect:/products";
    }
    // Xử lý khi nhấn nút Đăng ký
    @PostMapping("/register")
    public String processRegister(Account account) {
        // 1. Tự động mã hóa mật khẩu người dùng nhập vào
        account.setPassword(passwordEncoder.encode(account.getPassword()));

        // 2. Tự động gán quyền mặc định là ROLE_USER
        Role userRole = roleRepository.findByName("ROLE_USER");
        Set<Role> roles = new HashSet<>();
        roles.add(userRole);
        account.setRoles(roles);

        // 3. Lưu xuống Database
        accountRepository.save(account);

        // Đăng ký xong tự động chuyển về trang Đăng nhập
        return "redirect:/login";
    }
}