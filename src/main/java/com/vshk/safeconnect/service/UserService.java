package com.vshk.safeconnect.service;

import java.util.List;

import com.vshk.safeconnect.entity.UserEntity;

public interface UserService {
    void createUser(String firstName,String lastName,String email, String password);
    List<UserEntity> getAllUsers(); // ✅ додати цей метод
}
