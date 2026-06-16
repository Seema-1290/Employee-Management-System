package com.sit.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sit.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
Optional<User> findByUsername(String username);
}
