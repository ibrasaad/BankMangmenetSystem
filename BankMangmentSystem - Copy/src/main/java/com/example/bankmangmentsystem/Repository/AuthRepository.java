package com.example.bankmangmentsystem.Repository;

import com.example.bankmangmentsystem.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthRepository extends JpaRepository<User, Integer> {
    User findUserByUsername(String username);

    User findUserById(Integer id);
}
