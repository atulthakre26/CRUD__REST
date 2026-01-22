package com.example.demo.service;

import com.example.demo.dto.UserRequestDTO;
import com.example.demo.entity.User;

import java.util.List;

public interface UserService {

    User createUser(UserRequestDTO dto);
    List<User> getAllUser();

    User getUserById(Long id);
    User updateUser(Long id, UserRequestDTO dto);
    void deleteUser(Long id);

}

