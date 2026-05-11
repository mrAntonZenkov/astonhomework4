package com.example.userservice;

import com.example.userservice.dto.UserCreateDto;
import com.example.userservice.dto.UserResponseDto;
import com.example.userservice.dto.UserUpdateDto;
import com.example.userservice.entity.User;
import com.example.userservice.exception.UserAlreadyExistsException;
import com.example.userservice.exception.UserNotFoundException;
import com.example.userservice.mapper.UserMapper;
import com.example.userservice.repository.UserRepository;
import com.example.userservice.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {
    @Mock
    private UserRepository userRepository;
    private final UserMapper userMapper = new UserMapper();
    @InjectMocks
    private UserService userService;

    @BeforeEach
    void setUp() {
        userService = new UserService(userRepository, userMapper);
    }

    @Test
    void create_success() {
        UserCreateDto dto = new UserCreateDto("Alice", "alice@test.com", 25);
        User saved = new User();
        saved.setId(1L); saved.setName(dto.name()); saved.setEmail(dto.email());
        saved.setAge(dto.age()); saved.setCreatedAt(LocalDateTime.now());

        when(userRepository.findByEmail(dto.email())).thenReturn(Optional.empty());
        when(userRepository.save(any(User.class))).thenReturn(saved);

        UserResponseDto result = userService.create(dto);
        assertEquals(1L, result.id());
        verify(userRepository).save(any());
    }

    @Test
    void create_duplicate_throws() {
        UserCreateDto dto = new UserCreateDto("Bob", "bob@test.com", 30);
        when(userRepository.findByEmail(dto.email())).thenReturn(Optional.of(new User()));

        assertThrows(UserAlreadyExistsException.class, () -> userService.create(dto));
        verify(userRepository, never()).save(any());
    }

    @Test
    void update_success() {
        User existing = new User();
        existing.setId(1L); existing.setName("Old"); existing.setEmail("old@mail.com");
        existing.setAge(20); existing.setCreatedAt(LocalDateTime.now());

        UserUpdateDto dto = new UserUpdateDto("New", "new@mail.com", 25);
        when(userRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(userRepository.save(existing)).thenReturn(existing);

        UserResponseDto result = userService.update(1L, dto);
        assertEquals("New", result.name());
        assertEquals(25, result.age());
    }

    @Test
    void delete_notFound() {
        when(userRepository.existsById(1L)).thenReturn(false);
        assertThrows(UserNotFoundException.class, () -> userService.delete(1L));
    }
}
