package com.vshk.safeconnect.utils;

import java.time.LocalDateTime;
import java.util.UUID;

import org.apache.commons.lang3.StringUtils;

import com.vshk.safeconnect.entity.RoleEntity;
import com.vshk.safeconnect.entity.UserEntity;

public class UserUtils {
    public static UserEntity createUserEntity(String firstName, String lastName, String email, RoleEntity role) {
        return UserEntity.builder()
            .userId(UUID.randomUUID().toString())
            .firstName(firstName)
            .lastName(lastName)
            .email(email)
            .lastLogin(LocalDateTime.now())
            .accountNonExpired(true)
            .accountNonLocked(true)
            .enabled(false)
            .loginAttempts(0)
            .qrCodeSecret(StringUtils.EMPTY)
            .phone(StringUtils.EMPTY)
            .bio(StringUtils.EMPTY)
            .imageUrl(StringUtils.EMPTY)
            .role(role)
            .build();
    }
}
