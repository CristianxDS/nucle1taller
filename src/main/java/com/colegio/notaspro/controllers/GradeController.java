package com.colegio.notaspro.controllers;

import com.colegio.notaspro.models.Grade;
import com.colegio.notaspro.models.Professor;
import com.colegio.notaspro.models.Student;
import com.colegio.notaspro.models.Subject;
import com.colegio.notaspro.repository.ProfessorRepository;
import com.colegio.notaspro.repository.StudentRepository;
import com.colegio.notaspro.repository.SubjectRepository;
import com.colegio.notaspro.services.GradeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/grades")
public class GradeController {
    private final GradeService service;
    private final StudentRepository studentRepo;
    private final SubjectRepository subjectRepo;
    private final ProfessorRepository professorRepo;

    public GradeController(GradeService service, StudentRepository studentRepo,
                           SubjectRepository subjectRepo, ProfessorRepository professorRepo) {
        this.service = service; this.studentRepo = studentRepo;
        this.subjectRepo = subjectRepo; this.professorRepo = professorRepo;
    }

    @GetMapping
    public String list(Model model){
        model.addAttribute("grades", service.list());
        model.addAttribute("students", studentRepo.findAll());
        model.addAttribute("subjects", subjectRepo.findAll());
        model.addAttribute("professors", professorRepo.findAll());
        return "grades/list";
    }

    @GetMapping("/new")
    public String newForm(Model model){
        model.addAttribute("grade", new Grade());
        model.addAttribute("students", studentRepo.findAll());
        model.addAttribute("subjects", subjectRepo.findAll());
        model.addAttribute("professors", professorRepo.findAll());
        return "grades/form";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable("id") Long id, Model model){
        model.addAttribute("grade", service.get(id));
        model.addAttribute("students", studentRepo.findAll());
        model.addAttribute("subjects", subjectRepo.findAll());
        model.addAttribute("professors", professorRepo.findAll());
        return "grades/form";
    }

    @PostMapping("/save")
    public String save(@RequestParam(name="id", required=false) Long id,
                       @RequestParam(name="studentId") Long studentId,
                       @RequestParam(name="subjectId") Long subjectId,
                       @RequestParam(name="professorId") Long professorId,
                       @RequestParam(name="score") Double score,
                       @RequestParam(name="fecha", required=false) String fecha) {

        Grade g = (id != null) ? service.get(id) : new Grade();
        Student s = studentRepo.findById(studentId).orElseThrow();
        Subject subj = subjectRepo.findById(subjectId).orElseThrow();
        Professor p = professorRepo.findById(professorId).orElseThrow();

        g.setStudent(s);
        g.setSubject(subj);
        g.setProfessor(p);
        g.setScore(score);
        if (fecha != null && !fecha.isBlank()) g.setFecha(LocalDate.parse(fecha));

        service.save(g);
        return "redirect:/grades";
    }

    @PostMapping("/{id}/verify")
    public String verify(@PathVariable("id") Long id){
        Grade g = service.get(id);
        g.setVerified(true);
        service.save(g);
        return "redirect:/grades";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id){
        service.delete(id);
        return "redirect:/grades";
    }
}
