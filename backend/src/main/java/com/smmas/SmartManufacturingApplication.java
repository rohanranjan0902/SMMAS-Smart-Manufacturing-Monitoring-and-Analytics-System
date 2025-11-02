package com.smmas;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.smmas.model.Machine;
import com.smmas.model.User;
import com.smmas.repository.MachineRepository;
import com.smmas.repository.UserRepository;

@SpringBootApplication
public class SmartManufacturingApplication {
    public static void main(String[] args) {
        SpringApplication.run(SmartManufacturingApplication.class, args);
    }

    @Bean
    CommandLineRunner seed(UserRepository users, MachineRepository machines) {
        return args -> {
            if (users.findByEmail("admin@smmas.local").isEmpty()) {
                User u = new User();
                u.setName("Admin");
                u.setEmail("admin@smmas.local");
                u.setRole("ADMIN");
                u.setPasswordHash(new BCryptPasswordEncoder().encode("admin123"));
                users.save(u);
            }
            if (machines.findById("KILN-01").isEmpty()) {
                machines.save(new Machine("KILN-01", "Kiln #1", "Floor A", "KILN"));
            }
        };
    }
}
