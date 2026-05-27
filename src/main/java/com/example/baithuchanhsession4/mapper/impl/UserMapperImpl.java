package com.example.baithuchanhsession4.mapper.impl;

import com.example.baithuchanhsession4.dto.request.UserRequestDto;
import com.example.baithuchanhsession4.dto.response.UserResponseDto;
import com.example.baithuchanhsession4.entity.User;
import com.example.baithuchanhsession4.mapper.UserMapper;
import org.springframework.stereotype.Component;

@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toEntity(UserRequestDto requestDto) {
        if (requestDto == null) {
            return null;
        }
        return User.builder()
                .username(requestDto.getUsername())
                .email(requestDto.getEmail())
                .fullName(requestDto.getFullName())
                .build();
    }

    @Override
    public UserResponseDto toResponseDto(User entity) {
        if (entity == null) {
            return null;
        }
        return UserResponseDto.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .email(entity.getEmail())
                .fullName(entity.getFullName())
                .build();
    }
}
