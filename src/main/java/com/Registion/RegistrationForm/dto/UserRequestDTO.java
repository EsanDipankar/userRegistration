package com.Registion.RegistrationForm.dto;

import lombok.Data;

@Data
public class UserRequestDTO {
    private String userName;
    private String email;
    private String phoneNumber;
    private String password;
    private String districtName;
}
