package com.CofiiGlobal.Config;

import com.CofiiGlobal.Model.SystemRole;
import com.CofiiGlobal.Model.User;
import com.CofiiGlobal.Repository.UserRepo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.Set;

@Configuration
public class AdminBootstrapConfig {

    @Bean
    CommandLineRunner seedFirstAdmin(
            UserRepo repo,
            @Value("${app.admin.username}") String adminUsername,
            @Value("${app.admin.password}") String adminPassword) {
        return args -> {
            if (repo.count() == 0) {
                User admin = new User();
                admin.setFirstname("Udobi");
                admin.setLastname("Ikechukwu");
                admin.setUsername(adminUsername);
                admin.setPassword(new BCryptPasswordEncoder(12).encode(adminPassword));
                admin.setRole(Set.of(SystemRole.SUPER_ADMIN));
                repo.save(admin);
            }
        };
    }
}