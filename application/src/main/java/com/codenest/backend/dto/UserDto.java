package com.codenest.backend.dto;

public record UserDto(
        Long id,
        String firebaseUid,
        String name,
        String email,
        String photoUrl,
        String role
) {}