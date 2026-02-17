package com.security.api.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequestDto {
    private String username;
    private String password;
    private String firstName;
    private String lastName;
    private String mobileNumber;
    private String email;
    private List<String> roles;
}
