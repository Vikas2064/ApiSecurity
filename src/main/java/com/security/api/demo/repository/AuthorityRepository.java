package com.security.api.demo.repository;

import com.security.api.demo.model.AuthorityEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuthorityRepository
        extends JpaRepository<AuthorityEntity, Long> {

    List<AuthorityEntity> findByUsername(String username);
}

