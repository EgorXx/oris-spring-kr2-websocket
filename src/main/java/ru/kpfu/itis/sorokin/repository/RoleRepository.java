package ru.kpfu.itis.sorokin.repository;

import org.springframework.stereotype.Repository;
import ru.kpfu.itis.sorokin.model.Role;

import java.util.Optional;

@Repository
public class RoleRepository {

    public Optional<Role> findByName(String name) {
        String roleName = name.startsWith("ROLE_") ? name.substring(5) : name;
        try {
            return Optional.of(Role.valueOf(roleName));
        } catch (IllegalArgumentException e) {
            return Optional.empty();
        }
    }
}
