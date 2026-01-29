package com.example.auth_app_backend.Controller;

import com.example.auth_app_backend.DTOs.UserDto;
import com.example.auth_app_backend.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // --- 1. CREATE (Sign Up) ---
    @PostMapping
    public ResponseEntity<UserDto> createUser(@Valid @RequestBody UserDto userDto) {
        UserDto createdUser = userService.createUser(userDto);
        return new ResponseEntity<>(createdUser, HttpStatus.CREATED); // 201 is Perfect
    }

    // --- 2. READ ALL (Admin Only typically) ---
    @GetMapping
    public ResponseEntity<Iterable<UserDto>> getAllUsers() {
        // Optimization: No need to create a variable if you just return it.
        // HttpStatus.OK (200) is the correct standard for GET requests.
        return ResponseEntity.ok(userService.getAllUsers());
    }

    // --- 3. READ ONE (Get by ID) ---
    @GetMapping("/{userId}")
    public ResponseEntity<UserDto> getUserById(@PathVariable String userId)
    {
        UserDto userDto = userService.getUserById(userId);
        return ResponseEntity.ok(userDto);
    }

    // --- 4. READ ONE (Get by Email) ---
    @GetMapping("email/{email}")
    public ResponseEntity<UserDto> getUserByEmail(@PathVariable String email)
    {
        UserDto userDto = userService.getUserByEmail(email);
        return ResponseEntity.ok(userDto);
    }

    // --- 5. UPDATE (Edit Profile) ---
    @PutMapping("{userId}")
    public ResponseEntity<UserDto> updateUser(
            @PathVariable String userId,
            @Valid @RequestBody UserDto userDto
    ){
        UserDto updateUser = userService.updateUser(userDto, userId);
        return ResponseEntity.ok(updateUser);
    }

    // --- 6. DELETE (Remove Account) ---
    @DeleteMapping("{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable String userId)
    {
        userService.deleteUser(userId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}