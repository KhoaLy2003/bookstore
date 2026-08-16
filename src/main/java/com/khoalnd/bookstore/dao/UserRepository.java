package com.khoalnd.bookstore.dao;

import com.khoalnd.bookstore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.converter.json.GsonBuilderUtils;

public interface UserRepository extends JpaRepository<User, Integer> {
    User findByEmail(String email);
}
