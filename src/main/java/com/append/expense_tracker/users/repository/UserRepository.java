package com.append.expense_tracker.users.repository;

import com.append.expense_tracker.users.entity.UserEntity;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    UserEntity save(UserEntity user);
    Optional<UserEntity> findById(Long userId);
    List<UserEntity> findAll();
    void deleteById(Long userId);
    Optional<UserEntity> findByUsername(String username);

    UserEntity findByUsernameAndPassword(String username, String password);

    List<Object[]> getUsers();
    
    Object[] getUserBalance(Long userId);
}
