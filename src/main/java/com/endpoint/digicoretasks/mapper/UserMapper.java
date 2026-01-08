package com.endpoint.digicoretasks.mapper;

import com.endpoint.digicoretasks.dto.UserCreateRequest;
import com.endpoint.digicoretasks.dto.UserResponse;
import com.endpoint.digicoretasks.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toUserResponse(User user) {
        if (user == null) {
            return null;
        }
        return UserResponse.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .build();
    }

    public User toUser(UserCreateRequest request) {
        if (request == null) {
            return null;
        }
        return User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .build();
    }
}
