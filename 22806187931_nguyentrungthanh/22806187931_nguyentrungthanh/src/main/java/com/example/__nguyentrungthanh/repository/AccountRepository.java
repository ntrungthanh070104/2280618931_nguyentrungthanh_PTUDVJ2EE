package com.example.__nguyentrungthanh.repository;

import com.example.__nguyentrungthanh.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer> {
    // Tìm kiếm tài khoản dựa trên tên đăng nhập
    Optional<Account> findByUsername(String username);
}