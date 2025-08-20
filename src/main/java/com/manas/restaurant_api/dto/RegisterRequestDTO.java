package com.manas.restaurant_api.dto;

import lombok.Data;

import java.util.List;

@Data
public class RegisterRequestDTO {
    private String username;
    private String password;
    private List<String> roles;
}
