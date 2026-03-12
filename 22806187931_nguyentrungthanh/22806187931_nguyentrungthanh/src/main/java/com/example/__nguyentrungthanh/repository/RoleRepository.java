package com.example.__nguyentrungthanh.repository;

import com.example.__nguyentrungthanh.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
    // Hàm tìm kiếm Quyền theo tên (ví dụ: "ROLE_USER")
    Role findByName(String name);
}