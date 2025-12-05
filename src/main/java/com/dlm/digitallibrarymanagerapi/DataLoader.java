package com.dlm.digitallibrarymanagerapi;

import com.dlm.digitallibrarymanagerapi.model.ERole;
import com.dlm.digitallibrarymanagerapi.model.Role;
import com.dlm.digitallibrarymanagerapi.repository.RoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class DataLoader {

    // Este Bean é executado assim que o Spring Boot é inicializado
    @Bean
    public CommandLineRunner initData(RoleRepository roleRepository) {
        return args -> {
            // Verifica e insere as roles se não existirem
            Arrays.stream(ERole.values()).forEach(eRole -> {
                if (roleRepository.findByName(eRole).isEmpty()) {
                    Role role = new Role();
                    role.setName(eRole);
                    roleRepository.save(role);
                    System.out.println("Role inicializada: " + eRole.name());
                }
            });
        };
    }
}