package br.com.ibma.service;

import br.com.ibma.model.User;
import br.com.ibma.model.Ministry;
import br.com.ibma.repository.UserRepository;
import br.com.ibma.repository.MinistryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final MinistryRepository ministryRepository;
    private final PasswordEncoder passwordEncoder;

    @Transactional(readOnly = true)
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }

    @Transactional(readOnly = true)
    public List<User> findByMinistryId(Long ministryId) {
        return userRepository.findByMinistryId(ministryId);
    }

    @Transactional
    public User save(User user) {
        if (user.getId() == null && user.getCpf() != null && !user.getCpf().isEmpty()) {
            if (userRepository.existsByCpf(user.getCpf())) {
                throw new RuntimeException("CPF já cadastrado no sistema");
            }
        }
        
        if (user.getPassword() != null && !user.getPassword().isEmpty() && !isBCrypt(user.getPassword())) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        return userRepository.save(user);
    }

    private boolean isBCrypt(String password) {
        return password.startsWith("$2a$") || password.startsWith("$2b$") || password.startsWith("$2y$");
    }

    @Transactional
    public User getOrCreateGoogleUser(String email, String name) {
        return userRepository.findByEmail(email)
                .orElseGet(() -> {
                    User newUser = User.builder()
                            .email(email)
                            .name(name != null ? name : email.split("@")[0])
                            .password(passwordEncoder.encode("GOOGLE_AUTH_" + Math.random())) // Senha aleatória
                            .role(User.Role.MEMBRO)
                            .build();
                    return userRepository.save(newUser);
                });
    }

    @Transactional
    public User update(Long id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.setName(userDetails.getName());
        user.setEmail(userDetails.getEmail());
        user.setCpf(userDetails.getCpf());
        user.setPhone(userDetails.getPhone());
        user.setAddress(userDetails.getAddress());
        user.setBirthDate(userDetails.getBirthDate());
        user.setBaptized(userDetails.isBaptized());
        user.setSector(userDetails.getSector());
        if (userDetails.getRole() != null) {
            user.setRole(userDetails.getRole());
        }
        if (userDetails.getMinistry() != null) {
            user.setMinistry(userDetails.getMinistry());
        }
        
        return userRepository.save(user);
    }

    @Transactional
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    @Transactional
    public User updateMinistry(Long id, Long ministryId) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (ministryId == null || ministryId == 0) {
            user.setMinistry(null);
        } else {
            Ministry ministry = ministryRepository.findById(ministryId)
                    .orElseThrow(() -> new RuntimeException("Ministry not found"));
            user.setMinistry(ministry);
        }
        return userRepository.save(user);
    }

    public boolean checkPassword(String rawPassword, String encodedPassword) {
        return passwordEncoder.matches(rawPassword, encodedPassword);
    }
}
