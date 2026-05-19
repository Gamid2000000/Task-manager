package com.example.TaskManager1.Model;

import com.example.TaskManager1.Enum.Role;
import com.example.TaskManager1.Repo.PersonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final PersonRepository personRepository;
    private final PasswordEncoder passwordEncoder;

    public AdminInitializer(PersonRepository personRepository, PasswordEncoder passwordEncoder) {
        this.personRepository = personRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (personRepository.findByUsername("admin").isEmpty()) {
            Person admin = new Person();
            admin.setUsername("admin");
            admin.setYearOfBirth(2000);
            admin.setPassword(passwordEncoder.encode("admin")); // Замените NoOp на BCrypt в будущем
            admin.setRole(Role.valueOf("ROLE_ADMIN"));
            personRepository.save(admin);
        }
    }
}
