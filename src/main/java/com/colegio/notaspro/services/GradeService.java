package com.colegio.notaspro.services;

import com.colegio.notaspro.models.Grade;
import com.colegio.notaspro.repository.GradeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GradeService {
    private final GradeRepository repo;
    public GradeService(GradeRepository repo) { this.repo = repo; }
    public List<Grade> list() { return repo.findAll(); }
    public Grade save(Grade e) { return repo.save(e); }
    public Grade get(Long id) { return repo.findById(id).orElseThrow(); }
    public void delete(Long id) { repo.deleteById(id); }
}
