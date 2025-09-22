package com.colegio.notaspro.controllers;

import com.colegio.notaspro.models.Student;
import com.colegio.notaspro.models.Subject;
import com.colegio.notaspro.repository.SubjectRepository;
import com.colegio.notaspro.repository.GradeRepository;
import com.colegio.notaspro.services.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;
    private final SubjectRepository subjectRepo;
    private final GradeRepository gradeRepo;

    public StudentController(StudentService service, SubjectRepository subjectRepo, GradeRepository gradeRepo) {
        this.service = service; this.subjectRepo = subjectRepo; this.gradeRepo = gradeRepo;
    }

    @GetMapping
    public String list(Model model){
        model.addAttribute("students", service.list());
        model.addAttribute("subjects", subjectRepo.findAll());
        return "students/list";
    }

    @GetMapping("/new")
    public String newForm(Model model){
        model.addAttribute("student", new Student());
        model.addAttribute("subjects", subjectRepo.findAll());
        return "students/form";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable("id") Long id, Model model){
        model.addAttribute("student", service.get(id));
        model.addAttribute("subjects", subjectRepo.findAll());
        return "students/form";
    }

    @GetMapping("/{id}/report")
    public String report(@PathVariable("id") Long id, Model model){
        model.addAttribute("student", service.get(id));
        model.addAttribute("grades", gradeRepo.findByStudent_Id(id));
        return "students/report";
    }

    @PostMapping("/save")
    public String save(@RequestParam(name="id", required=false) Long id,
                       @RequestParam(name="nombre") String nombre,
                       @RequestParam(name="email", required=false) String email,
                       @RequestParam(name="fechaIngreso", required=false) String fechaIngreso,
                       @RequestParam(name="subjectIds", required=false) List<Long> subjectIds){
        Student s = (id != null) ? service.get(id) : new Student();
        s.setNombre(nombre);
        s.setEmail(email);
        if (fechaIngreso != null && !fechaIngreso.isBlank()) s.setFechaIngreso(LocalDate.parse(fechaIngreso));
        else s.setFechaIngreso(null);

        Set<Subject> subjects = new HashSet<>();
        if (subjectIds != null) subjects.addAll(subjectRepo.findAllById(subjectIds));
        s.setSubjects(subjects);

        service.save(s);
        return "redirect:/students";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable("id") Long id){
        service.delete(id);
        return "redirect:/students";
    }
}
