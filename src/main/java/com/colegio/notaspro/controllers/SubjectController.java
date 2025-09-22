package com.colegio.notaspro.controllers;

import com.colegio.notaspro.models.Subject;
import com.colegio.notaspro.services.SubjectService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/subjects")
public class SubjectController {
    private final SubjectService service;
    public SubjectController(SubjectService service){ this.service = service; }

    @GetMapping
    public String list(Model model){
        model.addAttribute("subjects", service.list());
        model.addAttribute("subject", new Subject());
        return "subjects/list";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Subject subject){
        service.save(subject);
        return "redirect:/subjects";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id){
        service.delete(id);
        return "redirect:/subjects";
    }
}
