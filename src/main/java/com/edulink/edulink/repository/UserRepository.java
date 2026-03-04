package com.edulink.edulink.repository;

import com.edulink.edulink.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    List<User> findByEnabledTrue();

    Optional<User> findByIdAndEnabledTrue(Long id);
}
