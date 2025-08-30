package com.append.expense_tracker.users.service;

import com.append.expense_tracker.users.dtos.UserDto;
import com.append.expense_tracker.users.entity.UserEntity;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface UserService {
    UserDto createUser(UserDto userDTO);
    Optional<UserDto> getUserById(Long userId);
    List<UserDto> getAllUsers();
    UserDto updateUser(Long userId, UserDto userDTO);
    void deleteUser(Long userId);

    UserEntity  checkCredentials(String username, String password);

    List<UserDto> getUsers();
    
    Map<String , String> getUserBalance(Long userId);
}
