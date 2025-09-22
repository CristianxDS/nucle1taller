package com.colegio.notaspro.controllers;

import com.colegio.notaspro.models.Role;
import com.colegio.notaspro.services.RoleService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/roles")
public class RoleController {
    private final RoleService service;
    public RoleController(RoleService service){ this.service = service; }

    @GetMapping
    public String list(Model model){
        model.addAttribute("roles", service.list());
        model.addAttribute("role", new Role());
        return "roles/list";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Role role){
        service.save(role);
        return "redirect:/roles";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id){
        service.delete(id);
        return "redirect:/roles";
    }
}
