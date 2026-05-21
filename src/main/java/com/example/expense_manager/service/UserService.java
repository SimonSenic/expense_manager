package com.example.expense_manager.service;

import com.example.expense_manager.dto.UserDTO;
import com.example.expense_manager.dto.in.UserIn;
import com.example.expense_manager.entity.User;
import com.example.expense_manager.exception.BusinessException;
import com.example.expense_manager.mapper.UserMapper;
import com.example.expense_manager.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserDTO createUser(UserIn userIn){
        if(userRepository.existsByUsername(userIn.getUsername())){
            throw new BusinessException("Username is already occupied");
        }
        if(userRepository.existsByEmail(userIn.getEmail())){
            throw new BusinessException("Email is already occupied");
        }

        User user = userMapper.dtoToEntity(userIn);
        user = userRepository.save(user);
        log.info("User successfully created - id: {}", user.getId());
        return userMapper.entityToDTO(user);
    }

    public Page<UserDTO> getUsers(Pageable pageable){
        return userMapper.entityToDTOs(userRepository.findAll(pageable));
    }

}
