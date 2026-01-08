package com.endpoint.digicoretasks;

import com.endpoint.digicoretasks.dto.UserCreateRequest;
import com.endpoint.digicoretasks.dto.UserResponse;
import com.endpoint.digicoretasks.entity.User;
import com.endpoint.digicoretasks.exception.ResourceNotFoundException;
import com.endpoint.digicoretasks.repository.UserRepository;
import com.endpoint.digicoretasks.service.Impl.UserServiceImpl;
import com.endpoint.digicoretasks.mapper.UserMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @InjectMocks
    private UserServiceImpl userService;

    private User testUser;
    private UserCreateRequest createRequest;
    private UUID testUserId;

    @BeforeEach
    void setUp() {
        testUserId = UUID.randomUUID();
        testUser = User.builder()
                .id(testUserId)
                .name("Sam Chi")
                .email("samchi@example.com")
                .build();

        createRequest = new UserCreateRequest("Sam Chi", "samchi@example.com");
    }

    @Test
    void createUser_ShouldReturnUserResponse() {
        when(userMapper.toUser(createRequest)).thenReturn(testUser);
        when(userRepository.save(any(User.class))).thenReturn(testUser);
        UserResponse mockResponse = new UserResponse(testUserId, "Sam Chi", "samchi@example.com");
        when(userMapper.toUserResponse(testUser)).thenReturn(mockResponse);

        UserResponse response = userService.createUser(createRequest);

        assertNotNull(response);
        assertEquals(testUser.getId(), response.getId());
        assertEquals(testUser.getName(), response.getName());
        assertEquals(testUser.getEmail(), response.getEmail());

        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void getUserById_WhenUserExists_ShouldReturnUserResponse() {
        when(userRepository.findById(testUserId)).thenReturn(Optional.of(testUser));
        UserResponse mockResponse = new UserResponse(testUserId, "Sam Chi", "samchi@example.com");
        when(userMapper.toUserResponse(testUser)).thenReturn(mockResponse);

        UserResponse response = userService.getUserById(testUserId);

        assertNotNull(response);
        assertEquals(testUser.getId(), response.getId());

        verify(userRepository, times(1)).findById(testUserId);
    }

    @Test
    void getUserById_WhenUserNotExists_ShouldThrowException() {
        when(userRepository.findById(testUserId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> userService.getUserById(testUserId));

        verify(userRepository, times(1)).findById(testUserId);
    }
}