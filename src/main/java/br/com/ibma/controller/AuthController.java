package br.com.ibma.controller;

import br.com.ibma.dto.AuthenticationResponse;
import br.com.ibma.dto.LoginRequestDTO;
import br.com.ibma.dto.TokenRequestDTO;
import br.com.ibma.dto.UserResponseDTO;
import br.com.ibma.model.User;
import br.com.ibma.security.JwtService;
import br.com.ibma.service.UserService;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.gson.GsonFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Value("${google.client.id:YOUR_GOOGLE_CLIENT_ID}")
    private String googleClientId;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequestDTO loginRequest) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );
        var user = userService.findByEmail(loginRequest.getEmail())
                .orElseThrow();
        var jwtToken = jwtService.generateToken(user);
        return ResponseEntity.ok(AuthenticationResponse.builder()
                .token(jwtToken)
                .user(UserResponseDTO.fromEntity(user))
                .build());
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@RequestBody User user) {
        user.setRole(User.Role.MEMBRO);
        User savedUser = userService.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(UserResponseDTO.fromEntity(savedUser));
    }
    @PostMapping("/google")
    public ResponseEntity<?> googleLogin(@RequestBody TokenRequestDTO tokenRequest) {
        try {
            System.out.println("[DEBUG_LOG] Received Google login request for client: " + googleClientId);
            
            GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(new NetHttpTransport(), new GsonFactory())
                    .setAudience(java.util.Collections.singletonList(googleClientId))
                    .build();

            GoogleIdToken idToken = verifier.verify(tokenRequest.getIdToken());
            if (idToken != null) {
                GoogleIdToken.Payload payload = idToken.getPayload();
                String email = payload.getEmail();
                String name = (String) payload.get("name");
                
                System.out.println("[DEBUG_LOG] Google token verified for: " + email);

                var optionalUser = userService.findByEmail(email);
                
                if (optionalUser.isPresent()) {
                    User user = optionalUser.get();
                    String token = jwtService.generateToken(user);
                    return ResponseEntity.ok(AuthenticationResponse.builder()
                            .token(token)
                            .user(UserResponseDTO.fromEntity(user))
                            .requiresRegistration(false)
                            .build());
                } else {
                    return ResponseEntity.ok(AuthenticationResponse.builder()
                            .requiresRegistration(true)
                            .email(email)
                            .name(name)
                            .build());
                }
            } else {
                System.err.println("[DEBUG_LOG] Invalid Google token received");
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Token do Google inválido");
            }
        } catch (Exception e) {
            System.err.println("[DEBUG_LOG] Error during social login: " + e.getMessage());
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Erro ao processar login social: " + e.getMessage());
        }
    }
}
