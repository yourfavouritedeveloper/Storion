package com.my.fileservice.dao.repository;

import com.my.fileservice.dao.entity.AuthEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AuthRepository extends JpaRepository<AuthEntity, UUID> {
    Optional<AuthEntity> findByUsername(String username);
}
