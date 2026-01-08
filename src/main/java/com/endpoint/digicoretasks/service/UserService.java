package com.endpoint.digicoretasks.service;

import com.endpoint.digicoretasks.dto.UserCreateRequest;
import com.endpoint.digicoretasks.dto.UserResponse;
import com.endpoint.digicoretasks.entity.User;

import java.util.UUID;

public interface UserService {
    UserResponse createUser(UserCreateRequest request);
    UserResponse getUserById(UUID id);
    User findUserEntityById(UUID id);
}
