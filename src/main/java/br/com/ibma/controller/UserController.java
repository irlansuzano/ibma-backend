package br.com.ibma.controller;

import br.com.ibma.dto.UserResponseDTO;
import br.com.ibma.model.User;
import br.com.ibma.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'PASTOR', 'LIDER_DE_MINISTERIO')")
    public ResponseEntity<List<UserResponseDTO>> getAllUsers(@RequestParam(required = false) Long ministryId) {
        List<User> users;
        if (ministryId != null) {
            users = userService.findByMinistryId(ministryId);
        } else {
            users = userService.findAll();
        }
        return ResponseEntity.ok(users.stream()
                .map(UserResponseDTO::fromEntity)
                .collect(Collectors.toList()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long id) {
        return userService.findById(id)
                .map(user -> ResponseEntity.ok(UserResponseDTO.fromEntity(user)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PASTOR') or authentication.name == @userService.findById(#id).get().email")
    public ResponseEntity<UserResponseDTO> updateUser(@PathVariable Long id, @jakarta.validation.Valid @RequestBody User user) {
        return ResponseEntity.ok(UserResponseDTO.fromEntity(userService.update(id, user)));
    }

    @PatchMapping("/{id}/ministry")
    @PreAuthorize("hasAnyRole('ADMIN', 'PASTOR', 'LIDER_DE_MINISTERIO')")
    public ResponseEntity<UserResponseDTO> updateMinistry(@PathVariable Long id, @RequestBody Long ministryId) {
        User user = userService.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        // Lógica de negócio poderia ser movida para o service
        if (ministryId == 0) {
            user.setMinistry(null);
        } else {
            // Aqui precisaria do ministryService para buscar a entidade
            // Por simplicidade, assumindo que o service trata ou injetando o repository
            // Vou delegar para o service para manter o controller limpo
            return ResponseEntity.ok(UserResponseDTO.fromEntity(userService.updateMinistry(id, ministryId)));
        }
        return ResponseEntity.ok(UserResponseDTO.fromEntity(userService.save(user)));
    }

    @PatchMapping("/{id}/role")
    @PreAuthorize("hasAnyRole('ADMIN', 'PASTOR')")
    public ResponseEntity<UserResponseDTO> updateRole(@PathVariable Long id, @RequestBody String role) {
        User user = userService.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        // Remove quotes if present
        String roleStr = role.replace("\"", "");
        user.setRole(User.Role.valueOf(roleStr));
        return ResponseEntity.ok(UserResponseDTO.fromEntity(userService.save(user)));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'PASTOR')")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
