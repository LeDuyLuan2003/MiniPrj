package com.example.MiniTask_BE.mapper;


import com.example.MiniTask_BE.dto.auth.RegisterResponse;
import com.example.MiniTask_BE.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    RegisterResponse toRegisterResponse(User user);

}
