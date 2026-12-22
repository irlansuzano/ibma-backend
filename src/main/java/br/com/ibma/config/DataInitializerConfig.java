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
        };
    }

    private boolean isBCrypt(String password) {
        return password.startsWith("$2a$") || password.startsWith("$2b$") || password.startsWith("$2y$");
    }
}
