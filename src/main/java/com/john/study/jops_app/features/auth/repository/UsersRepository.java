package com.john.study.jops_app.features.auth.repository;

import com.john.study.jops_app.features.auth.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UsersRepository extends JpaRepository<User, UUID> {

    Optional<User> findUserByEmail(String email);
    boolean existsByEmail(String email);

}
