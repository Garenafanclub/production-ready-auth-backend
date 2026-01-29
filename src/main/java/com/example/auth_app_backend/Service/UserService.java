package com.example.auth_app_backend.Service;

import com.example.auth_app_backend.DTOs.UserDto;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    UserDto createUser(UserDto userDto);
    UserDto getUserById(String userId);
    UserDto getUserByEmail(String email);
    UserDto updateUser(UserDto userDto, String userId);
    void deleteUser(String userId);
    Iterable<UserDto> getAllUsers();
}
