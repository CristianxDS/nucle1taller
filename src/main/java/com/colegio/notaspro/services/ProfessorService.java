package com.colegio.notaspro.services;

import com.colegio.notaspro.models.Professor;
import com.colegio.notaspro.repository.ProfessorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProfessorService {
    private final ProfessorRepository repo;
    public ProfessorService(ProfessorRepository repo) { this.repo = repo; }
    public List<Professor> list() { return repo.findAll(); }
    public Professor save(Professor e) { return repo.save(e); }
    public Professor get(Long id) { return repo.findById(id).orElseThrow(); }
    public void delete(Long id) { repo.deleteById(id); }
}
