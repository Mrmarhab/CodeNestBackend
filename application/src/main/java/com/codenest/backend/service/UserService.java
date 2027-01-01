package com.codenest.backend.service;

import com.codenest.backend.dto.UserDto;
import com.codenest.backend.entity.User;
import com.codenest.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional
    public User getOrCreateFromJwt(Jwt jwt) {
        String firebaseUid = jwt.getSubject();
        String email = jwt.getClaimAsString("email");
        String claimName = jwt.getClaimAsString("name");
        String photoUrl = jwt.getClaimAsString("picture");

        String safeEmail = (email != null && !email.isBlank())
                ? email.trim().toLowerCase()
                : firebaseUid + "@firebase.local";

        String safeName = (claimName != null && !claimName.isBlank())
                ? claimName.trim()
                : safeEmail.split("@")[0];

        if (safeName.length() > 120) {
            safeName = safeName.substring(0, 120);
        }

        // 1. Existing Firebase user
        User existing = userRepository.findByFirebaseUid(firebaseUid).orElse(null);
        if (existing != null) {
            boolean changed = false;
            if (!safeName.equals(existing.getName())) {
                existing.setName(safeName);
                changed = true;
            }
            if (photoUrl != null && !photoUrl.equals(existing.getPhotoUrl())) {
                existing.setPhotoUrl(photoUrl);
                changed = true;
            }
            return changed ? userRepository.save(existing) : existing;
        }

        // 2. Brand-new Google account -> create row automatically
        User newUser = User.builder()
                .firebaseUid(firebaseUid)
                .name(safeName)
                .email(safeEmail)
                .photoUrl(photoUrl)
                .passwordHash(null)
                .role("STUDENT")
                .createdAt(OffsetDateTime.now())
                .build();

        return userRepository.save(newUser);
    }

    public UserDto toDto(User user) {
        return new UserDto(
                user.getId(),
                user.getFirebaseUid(),
                user.getName(),
                user.getEmail(),
                user.getPhotoUrl(),
                user.getRole()
        );
    }
}