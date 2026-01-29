package com.example.auth_app_backend.Service;

import com.example.auth_app_backend.DTOs.UserDto;
import com.example.auth_app_backend.Entity.User;
import com.example.auth_app_backend.Repository.UserRepo;
import com.example.auth_app_backend.Mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor // GENERATE CONSTRUCTOR INJECTION FOR FINAL FIELDS...
// 1. DEFAULT: Optimize for reading (Faster for getAllUsers, getUserById)
@Transactional(readOnly = true)
public class UserServiceImp implements UserService{

    private final UserRepo userRepo;
    private final UserMapper userMapper; // 1. Inject the Mapper
  //  private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserDto createUser(UserDto userDto) {
        if(userDto.getEmail() == null || userDto.getEmail().isBlank())
            throw new IllegalArgumentException("Email is Required");
        if (userRepo.existsByEmail(userDto.getEmail())) {
            throw new RuntimeException("Email already exists"); // Create a custom Exception class for production
        }
        // 2. Use MapStruct to convert
        User user = userMapper.toEntity(userDto);

        // 3. Handle manual fields MapStruct shouldn't touch (Business Logic)
        // user.setPassword(passwordEncoder.encode(userDto.getPassword()));

        User savedUser = userRepo.save(user);

        // 4. Use MapStruct to return DTO
        return userMapper.toDto(savedUser);
    }

    @Override
    public UserDto getUserById(String userId) {
        UUID id = UUID.fromString(userId);
        User user = userRepo.findById(id)
                .orElseThrow(()-> new RuntimeException("User not found"));
        return userMapper.toDto(user);
    }

    @Override
    public UserDto getUserByEmail(String email) {
        User user = userRepo.findByEmail(email)
                .orElseThrow(()-> new RuntimeException("Email not found"));
        return userMapper.toDto(user);
    }

    @Override
    @Transactional
    public UserDto updateUser(UserDto userDto, String userId) {
        UUID id = UUID.fromString(userId);
        // 1. Find existing user
        User existingUser = userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        // 2. Update ONLY allowed fields (Partial Update)
        // We do NOT use the mapper here because we don't want to overwrite
        // the password or email with nulls if they are missing in the DTO.
        if (userDto.getName() != null && !userDto.getName().isBlank()) {
            existingUser.setName(userDto.getName());
        }
        if(userDto.getImage() != null)
        {
            existingUser.setImage(userDto.getImage());
        }
        User updatedUser = userRepo.save(existingUser);
        return userMapper.toDto(updatedUser);
    }

    @Override
    @Transactional // Write operation
    public void deleteUser(String userId) {
        UUID id = UUID.fromString(userId);
        // 1. Check if user exists before trying to delete
        if (!userRepo.existsById(id)) {
            throw new RuntimeException("User not found");
        }
        userRepo.deleteById(id);
    }

    @Override
    public Iterable<UserDto> getAllUsers() {
        // 1. Fetch all users from database
        List<User> users = userRepo.findAll();

        // 2. Create an empty list to hold the DTOs
        List<UserDto> userDto = new ArrayList<>();

        // 3. Loop through every User entity
        for(User user : users)
        {
            // Convert Entity -> DTO
            UserDto dto = userMapper.toDto(user);

            // Add to the new list
            userDto.add(dto);
        }
        return userDto;
    }
}
