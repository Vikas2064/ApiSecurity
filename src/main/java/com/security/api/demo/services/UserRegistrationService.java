package com.security.api.demo.services;

import com.security.api.demo.dto.UserRegistrationRequest;
import com.security.api.demo.model.AuthorityEntity;
import com.security.api.demo.model.UserEntity;
import com.security.api.demo.repository.AuthorityRepository;
import com.security.api.demo.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UserRegistrationService {

    private final UserRepository userRepo;
    private final AuthorityRepository authorityRepo;
    private final PasswordEncoder passwordEncoder;

    public UserRegistrationService(
            UserRepository userRepo,
            AuthorityRepository authorityRepo,
            PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.authorityRepo = authorityRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(UserRegistrationRequest request) {

        if (userRepo.findByUsername(request.getUsername()).isPresent()) {
            throw new IllegalStateException("Username already exists");
        }

        UserEntity user = new UserEntity();
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setEnabled(true);

        userRepo.save(user);

        for (String role : request.getRoles()) {
            AuthorityEntity authority = new AuthorityEntity();
            authority.setUsername(user.getUsername());
            authority.setAuthority("ROLE_" + role);

            authorityRepo.save(authority);
        }
    }
}

