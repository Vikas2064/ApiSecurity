package com.security.api.demo.config;

import com.security.api.demo.security.CustomLoginFilter;
import com.security.api.demo.security.DatabaseAuthenticationProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    private final DatabaseAuthenticationProvider authProvider;

    public SecurityConfig(DatabaseAuthenticationProvider authProvider) {
        this.authProvider = authProvider;
    }


    @Bean
    public AuthenticationManager authenticationManager(
            AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http,
            AuthenticationConfiguration config,
            AuthenticationProvider authProvider) throws Exception {

        AuthenticationManager authenticationManager =
                config.getAuthenticationManager();

        CustomLoginFilter customLoginFilter =
                new CustomLoginFilter(authenticationManager);

        customLoginFilter.setFilterProcessesUrl("/login");

        http
                .csrf(AbstractHttpConfigurer::disable)
                .httpBasic(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .authenticationProvider(authProvider)
                .addFilterBefore(customLoginFilter, UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/login", "/api/users/register").permitAll()
                        .anyRequest().authenticated()
                );

        return http.build();
    }

}
