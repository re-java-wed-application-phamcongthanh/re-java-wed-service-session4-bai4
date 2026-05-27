package com.example.baithuchanhsession4.service;

import com.example.baithuchanhsession4.dto.request.UserRequestDto;
import com.example.baithuchanhsession4.dto.response.UserResponseDto;

import java.util.List;

public interface UserService {
    UserResponseDto createUser(UserRequestDto requestDto);
    UserResponseDto getUserById(Long id);
    List<UserResponseDto> getAllUsers();
    UserResponseDto updateUser(Long id, UserRequestDto requestDto);
    void deleteUser(Long id);
}
