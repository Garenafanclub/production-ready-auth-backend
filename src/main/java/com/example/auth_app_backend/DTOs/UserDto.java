package com.example.auth_app_backend.DTOs;

import com.example.auth_app_backend.Entity.Provider;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDto {

    private UUID id;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format") // Checks for @ and .com structures
    private String email;

    @NotBlank(message = "Name cannot be empty") // Rejects "" and " "
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    private String name;

    // --- SECURITY CRITICAL ---
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters long")
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY) // Accepts input, hides output
    private String password;

    private String image;
    private boolean enabled = true;
    private Instant createdAt = Instant.now();
    private Instant updatedAt = Instant.now();
    private Provider provider = Provider.LOCAL;
    private Set<Role_DTO> roles = new HashSet<>();
}
