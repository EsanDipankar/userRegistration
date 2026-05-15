package com.Registion.RegistrationForm.service;

import com.Registion.RegistrationForm.dto.ApiResponseDto;
import com.Registion.RegistrationForm.dto.UserDao;
import com.Registion.RegistrationForm.entity.User;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserDao userDao;


    @Override
    public ApiResponseDto registerUser(
            UserRequestDto requestDto) {

        // Check if email already exists
        Optional<User> existingUser =
                userDao.findByEmail(
                        requestDto.getEmail());

        if (existingUser.isPresent()) {

            return new ApiResponseDto(
                    "User already exists with this email",
                    false
            );
        }

        // Create entity object
        User user = new User();

        user.setUserName(
                requestDto.getUserName());

        user.setEmail(
                requestDto.getEmail());

        user.setPhoneNumber(
                requestDto.getPhoneNumber());

        user.setPassword(
                requestDto.getPassword());

        user.setDistrictName(
                requestDto.getDistrictName());

        // Save user
        userDao.save(user);

        return new ApiResponseDto(
                "User Registered Successfully",
                true
        );
    }

    @Override
    public List<User> getAllUsers() {

        return userDao.findAll();
    }

    @Override
    public String getDistrictName() {

        /*
           Normally district comes from:
           DB / external API / pincode API

           For demo returning hardcoded.
         */

        return "Patna";
    }
}
