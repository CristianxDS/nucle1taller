package com.colegio.notaspro.controllers;

import com.colegio.notaspro.models.Professor;
import com.colegio.notaspro.models.Subject;
import com.colegio.notaspro.repository.GradeRepository;
import com.colegio.notaspro.repository.SubjectRepository;
import com.colegio.notaspro.services.ProfessorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/professors")
public class ProfessorController {
    private final ProfessorService service;
    private final SubjectRepository subjectRepo;
    private final GradeRepository gradeRepo;

    public ProfessorController(ProfessorService service, SubjectRepository subjectRepo, GradeRepository gradeRepo) {
        this.service = service; this.subjectRepo = subjectRepo; this.gradeRepo = gradeRepo;
    }

    @GetMapping
    public String list(Model model){
        model.addAttribute("professors", service.list());
        model.addAttribute("subjects", subjectRepo.findAll());
        return "professors/list";
    }

    @GetMapping("/new")
    public String newForm(Model model){
        model.addAttribute("professor", new Professor());
        model.addAttribute("subjects", subjectRepo.findAll());
        return "professors/form";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable("id") Long id, Model model){
        model.addAttribute("professor", service.get(id));
        model.addAttribute("subjects", subjectRepo.findAll());
        return "professors/form";
    }

    @GetMapping("/{id}/grades")
    public String grades(@PathVariable("id") Long id, Model model){
        model.addAttribute("professor", service.get(id));
        model.addAttribute("grades", gradeRepo.findByProfessor_Id(id));
        return "professors/grades";
    }

    @PostMapping("/save")
    public String save(@RequestParam(name="id", required=false) Long id,
                       @RequestParam(name="nombre") String nombre,
                       @RequestParam(name="email", required=false) String email,
                       @RequestParam(name="subjectIds", required=false) List<Long> subjectIds){
        Professor p = (id != null) ? service.get(id) : new Professor();
        p.setNombre(nombre);
        p.setEmail(email);

        Set<Subject> subjects = new HashSet<>();
        if (subjectIds != null) subjects.addAll(subjectRepo.findAllById(subjectIds));
        p.setSubjects(subjects);

        service.save(p);
        return "redirect:/professors";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id){
        service.delete(id);
        return "redirect:/professors";
    }
}
