package com.security.api.demo.security;

import com.security.api.demo.model.UserEntity;
import com.security.api.demo.repository.AuthorityRepository;
import com.security.api.demo.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DatabaseUserDetailsService
        implements UserDetailsService {

    private final UserRepository userRepo;
    private final AuthorityRepository authRepo;

    public DatabaseUserDetailsService(
            UserRepository userRepo,
            AuthorityRepository authRepo) {
        this.userRepo = userRepo;
        this.authRepo = authRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {

        UserEntity user = userRepo.findByUsername(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        List<GrantedAuthority> authorities =
                authRepo.findByUsername(username)
                        .stream()
                        .map(a -> (GrantedAuthority)
                                new SimpleGrantedAuthority(a.getAuthority()))
                        .toList();


        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                user.isEnabled(),
                true,
                true,
                true,
                authorities
        );
    }
}
