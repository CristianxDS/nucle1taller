// RoleService.java
package com.colegio.notaspro.services;

import com.colegio.notaspro.models.Role;
import com.colegio.notaspro.repository.RoleRepository;
import com.colegio.notaspro.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class RoleService {
    private final RoleRepository roleRepo;
    private final UserRepository userRepo;

    public RoleService(RoleRepository roleRepo, UserRepository userRepo) {
        this.roleRepo = roleRepo;
        this.userRepo = userRepo;
    }

    public java.util.List<Role> list() { return roleRepo.findAll(); }
    public Role save(Role r) { return roleRepo.save(r); }
    public Role get(Long id) { return roleRepo.findById(id).orElseThrow(); }

    @Transactional
    public void delete(Long id) {
        Role role = roleRepo.findById(id).orElseThrow();

        // (opcional) proteger roles base
        if ("ADMIN".equalsIgnoreCase(role.getName()) || "USER".equalsIgnoreCase(role.getName())) {
            throw new IllegalArgumentException("No se puede eliminar el rol base: " + role.getName());
        }

        // 1) desasociar de usuarios
        userRepo.findByRoles_Id(id).forEach(u -> u.getRoles().remove(role));

        // 2) borrar el rol
        roleRepo.delete(role);
    }
}
