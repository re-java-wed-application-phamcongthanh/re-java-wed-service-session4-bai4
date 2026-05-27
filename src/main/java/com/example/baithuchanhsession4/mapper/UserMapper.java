package com.example.baithuchanhsession4.mapper;

import com.example.baithuchanhsession4.dto.request.UserRequestDto;
import com.example.baithuchanhsession4.dto.response.UserResponseDto;
import com.example.baithuchanhsession4.entity.User;

public interface UserMapper {
    User toEntity(UserRequestDto requestDto);
    UserResponseDto toResponseDto(User entity);
}
