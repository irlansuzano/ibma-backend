package br.com.ibma.config;

import br.com.ibma.model.Event;
import br.com.ibma.model.Ministry;
import br.com.ibma.model.User;
import br.com.ibma.service.EventService;
import br.com.ibma.service.MinistryService;
import br.com.ibma.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataInitializerConfig {

    private final UserService userService;
    private final EventService eventService;
    private final MinistryService ministryService;

    @Bean
    public CommandLineRunner initData() {
        return args -> {
//            // Garantir que exista pelo menos um administrador
//            if (userService.findByEmail("admin@ibma.com.br").isEmpty()) {
//                User admin = User.builder()
//                        .name("Administrador")
//                        .email("admin@ibma.com.br")
//                        .password("admin123") // Será codificado pelo UserService.save()
//                        .role(User.Role.ADMIN)
//                        .build();
//                userService.save(admin);
//                System.out.println("[DEBUG_LOG] Usuário administrador padrão criado: admin@ibma.com.br / admin123");
//            }
//
//            // Auto-repair: Codificar senhas em texto plano inseridas manualmente no banco
//            userService.findAll().forEach(user -> {
//                String password = user.getPassword();
//                if (password != null && !password.isEmpty() && !isBCrypt(password)) {
//                    System.out.println("[DEBUG_LOG] Corrigindo senha em texto plano para o usuário: " + user.getEmail());
//                    user.setPassword(password); // O UserService.save() irá codificar
//                    userService.save(user);
//                }
//            });
        };
    }

    private boolean isBCrypt(String password) {
        return password.startsWith("$2a$") || password.startsWith("$2b$") || password.startsWith("$2y$");
    }
}
