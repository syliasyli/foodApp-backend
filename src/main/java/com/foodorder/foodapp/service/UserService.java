package com.foodorder.foodapp.service;

import com.foodorder.foodapp.model.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User updateUser(Long id, User updatedUser);
    User getUserById(Long id);
    List<User> getAllUsers();
    void deleteUser(Long id);
}
