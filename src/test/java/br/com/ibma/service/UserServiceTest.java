package br.com.ibma.service;

import br.com.ibma.model.User;
import br.com.ibma.repository.UserRepository;
import br.com.ibma.repository.MinistryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private MinistryRepository ministryRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(1L);
        user.setName("Test User");
        user.setEmail("test@test.com");
        user.setPassword("password123");
    }

    @Test
    void findAll_ShouldReturnList() {
        when(userRepository.findAll()).thenReturn(Arrays.asList(user));

        List<User> result = userService.findAll();

        assertThat(result).hasSize(1);
        verify(userRepository).findAll();
    }

    @Test
    void findByEmail_ShouldReturnUser() {
        when(userRepository.findByEmail("test@test.com")).thenReturn(Optional.of(user));

        Optional<User> result = userService.findByEmail("test@test.com");

        assertThat(result).isPresent();
        assertThat(result.get().getEmail()).isEqualTo("test@test.com");
    }

    @Test
    void save_WhenNewPassword_ShouldEncode() {
        when(passwordEncoder.encode("password123")).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(user);

        User toSave = new User();
        toSave.setPassword("password123");

        userService.save(toSave);

        assertThat(toSave.getPassword()).isEqualTo("encodedPassword");
        verify(passwordEncoder).encode("password123");
        verify(userRepository).save(toSave);
    }

    @Test
    void save_WhenAlreadyEncoded_ShouldNotEncodeAgain() {
        User encodedUser = new User();
        encodedUser.setPassword("$2a$10$something");
        when(userRepository.save(any(User.class))).thenReturn(encodedUser);

        userService.save(encodedUser);

        verify(passwordEncoder, never()).encode(anyString());
    }

    @Test
    void save_WhenCpfExists_ShouldThrowException() {
        when(userRepository.existsByCpf("12345678900")).thenReturn(true);

        User toSave = new User();
        toSave.setCpf("12345678900");

        assertThatThrownBy(() -> userService.save(toSave))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("CPF já cadastrado no sistema");

        verify(userRepository, never()).save(any(User.class));
    }

    @Test
    void getOrCreateGoogleUser_ShouldReturnExistingUser() {
        when(userRepository.findByEmail("test@test.com")).thenReturn(Optional.of(user));

        User result = userService.getOrCreateGoogleUser("test@test.com", "Google User");

        assertThat(result).isEqualTo(user);
        verify(userRepository, never()).save(any(User.class));
    }
}
