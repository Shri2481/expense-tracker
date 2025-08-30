package com.append.expense_tracker.users.service;

import com.append.expense_tracker.users.dtos.UserDto;
import com.append.expense_tracker.users.entity.UserEntity;
import com.append.expense_tracker.users.repository.UserRepository;
import com.append.expense_tracker.utils.controller.Utils;

import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.xml.validation.Validator;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	@Autowired
	UserRepository userRepository;
	@Autowired
    Utils utils;
    
    private UserDto toDTO(UserEntity entity) {
        return UserDto.builder()
                .userId(entity.getUserId())
                .username(entity.getUsername())
                .password(entity.getPassword())
                .email(entity.getEmail())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    // Helper: Convert DTO to Entity
    private UserEntity toEntity(UserDto dto) {
        return UserEntity.builder()
                .userId(dto.getUserId())
                .username(dto.getUsername())
                .password(dto.getPassword())
                .email(dto.getEmail())
                .createdAt(dto.getCreatedAt())
                .updatedAt(dto.getUpdatedAt())
                .build();
    }

    @Override
    public UserDto createUser(UserDto userDTO) {
        UserEntity entity = toEntity(userDTO);
        entity.setCreatedAt(LocalDateTime.now());
        entity.setUpdatedAt(LocalDateTime.now());
        UserEntity saved = userRepository.save(entity);
        return toDTO(saved);
    }

    @Override
    public Optional<UserDto> getUserById(Long userId) {
        return userRepository.findById(userId).map(this::toDTO);
    }

    @Override
    public List<UserDto> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserDto updateUser(Long userId, UserDto userDTO) {

        Optional<UserEntity> existingOpt = userRepository.findById(userId);
        if (existingOpt.isEmpty()) {
            throw new RuntimeException("User not found with id: " + userId);
        }
        UserEntity existing = existingOpt.get();

        // Update fields
        existing.setUsername(userDTO.getUsername());
        existing.setPassword(userDTO.getPassword());
        existing.setEmail(userDTO.getEmail());
        existing.setUpdatedAt(LocalDateTime.now());

        UserEntity updated = userRepository.save(existing);
        return toDTO(updated);
    }

    @Override
    public void deleteUser(Long userId) {
        userRepository.deleteById(userId);
    }

    @Override
    public UserEntity checkCredentials(String username, String password) {
        return userRepository.findByUsernameAndPassword(username, password);
    }

    @Override
    public List<UserDto> getUsers() {
        List<Object[]> userEntityList = userRepository.getUsers();
        List<UserDto> userDto = new ArrayList<UserDto>();

         for(Object[] obj : userEntityList){
             UserDto dto = new UserDto();

             dto.setUserId(obj[0]!=null ? (Long)obj[0] : 0L);
             dto.setUsername(obj[1]!=null ? obj[1].toString() : "");
             userDto.add(dto);

         }

         return userDto;
    }

    @Override
    public Map<String, String> getUserBalance(Long userId) {
        Object[] obj = userRepository.getUserBalance(userId);
        Map<String, String> map = new LinkedHashMap<>();

        if (obj == null) {
           
            map.put("creditedBalance", "₹0.00");
            map.put("month", "");
            map.put("year", "");
            return map;
        }

        String balance = utils.formatAmountInINR((BigDecimal) obj[0]);
        
        map.put("creditedBalance", balance != null ? balance : "₹0.00");
        map.put("month", obj[1] != null ? obj[1].toString() : "");
        map.put("year", obj[2] != null ? obj[2].toString() : "");

        return map;
    }


}
