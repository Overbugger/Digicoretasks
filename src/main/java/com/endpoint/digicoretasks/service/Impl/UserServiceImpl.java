package com.endpoint.digicoretasks.service.Impl;

import java.util.UUID;


import com.endpoint.digicoretasks.dto.UserCreateRequest;
import com.endpoint.digicoretasks.dto.UserResponse;
import com.endpoint.digicoretasks.entity.User;
import com.endpoint.digicoretasks.exception.ResourceNotFoundException;
import com.endpoint.digicoretasks.repository.UserRepository;
import com.endpoint.digicoretasks.service.UserService;
import com.endpoint.digicoretasks.mapper.UserMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @Transactional
    public UserResponse createUser(UserCreateRequest request) {
        User user = userMapper.toUser(request);

        User savedUser = userRepository.save(user);

        return userMapper.toUserResponse(savedUser);
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        return userMapper.toUserResponse(user);
    }

    @Transactional(readOnly = true)
    public User findUserEntityById(UUID id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }
}