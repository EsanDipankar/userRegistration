package com.Registion.RegistrationForm.service;

import com.Registion.RegistrationForm.dto.ApiResponseDto;
import com.Registion.RegistrationForm.entity.User;

import java.util.List;

public interface UserService {
    ApiResponseDto registerUser(
            UserRequestDto requestDto);

    List<User> getAllUsers();

    String getDistrictName();
}
