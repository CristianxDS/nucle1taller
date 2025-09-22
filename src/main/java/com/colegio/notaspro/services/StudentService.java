package com.colegio.notaspro.services;

import com.colegio.notaspro.models.Student;
import com.colegio.notaspro.repository.StudentRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repo;
    public StudentService(StudentRepository repo) { this.repo = repo; }
    public List<Student> list() { return repo.findAll(); }
    public Student save(Student e) { return repo.save(e); }
    public Student get(Long id) { return repo.findById(id).orElseThrow(); }
    public void delete(Long id) { repo.deleteById(id); }
}
