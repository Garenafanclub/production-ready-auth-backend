package com.example.auth_app_backend.Mapper;

import com.example.auth_app_backend.DTOs.UserDto;
import com.example.auth_app_backend.Entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring") // Makes it a Spring Bean (@Component)
public interface UserMapper {

    // MapStruct automatically handles UUID <-> String conversion!

    // Entity -> DTO
    // --- 2. SECURITY FIX ---
    // Prevents the Hashed Password from ever entering the DTO memory.
    @Mapping(target = "password", ignore = true)
    UserDto toDto(User user);

    // DTO -> Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "roles", ignore = true)
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "provider", ignore = true)
    User toEntity(UserDto userDto);
}
