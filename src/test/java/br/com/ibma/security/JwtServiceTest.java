package br.com.ibma.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.ArrayList;

import static org.assertj.core.api.Assertions.assertThat;

class JwtServiceTest {

    private JwtService jwtService;
    private UserDetails userDetails;

    @BeforeEach
    void setUp() {
        jwtService = new JwtService();
        // Set private fields using ReflectionTestUtils since they are @Value
        ReflectionTestUtils.setField(jwtService, "secret", "9a4f2c8d3b7a1e6f4g8h9i0j1k2l3m4n5o6p7q8r9s0t1u2v3w4x5y6z7a8b9c0d");
        ReflectionTestUtils.setField(jwtService, "expiration", 600000L);
        
        userDetails = new User("test@test.com", "password", new ArrayList<>());
    }

    @Test
    void generateToken_ShouldCreateValidToken() {
        String token = jwtService.generateToken(userDetails);
        
        assertThat(token).isNotBlank();
        assertThat(jwtService.extractUsername(token)).isEqualTo("test@test.com");
    }

    @Test
    void isTokenValid_WhenCorrectUser_ShouldReturnTrue() {
        String token = jwtService.generateToken(userDetails);
        
        boolean isValid = jwtService.isTokenValid(token, userDetails);
        
        assertThat(isValid).isTrue();
    }

    @Test
    void isTokenValid_WhenWrongUser_ShouldReturnFalse() {
        String token = jwtService.generateToken(userDetails);
        UserDetails otherUser = new User("other@test.com", "password", new ArrayList<>());
        
        boolean isValid = jwtService.isTokenValid(token, otherUser);
        
        assertThat(isValid).isFalse();
    }
}
