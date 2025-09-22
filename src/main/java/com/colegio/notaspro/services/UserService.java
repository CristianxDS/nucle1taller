package com.colegio.notaspro.services;

import com.colegio.notaspro.models.Role;
import com.colegio.notaspro.models.User;
import com.colegio.notaspro.repository.RoleRepository;
import com.colegio.notaspro.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User register(User u) {
        if (userRepository.existsByUsername(u.getUsername())) {
            throw new IllegalArgumentException("El nombre de usuario ya existe");
        }
        if (userRepository.existsByEmail(u.getEmail())) {
            throw new IllegalArgumentException("El email ya está registrado");
        }
        Role roleUser = roleRepository.findByName("USER").orElseGet(() -> roleRepository.save(new Role(null, "USER")));
        u.setPassword(passwordEncoder.encode(u.getPassword()));
        u.getRoles().add(roleUser);
        u.setEnabled(true);
        return userRepository.save(u);
    }
}
