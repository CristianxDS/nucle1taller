package com.colegio.notaspro.services;

import com.colegio.notaspro.models.Subject;
import com.colegio.notaspro.repository.SubjectRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubjectService {
    private final SubjectRepository repo;
    public SubjectService(SubjectRepository repo) { this.repo = repo; }
    public List<Subject> list() { return repo.findAll(); }
    public Subject save(Subject e) { return repo.save(e); }
    public Subject get(Long id) { return repo.findById(id).orElseThrow(); }
    public void delete(Long id) { repo.deleteById(id); }
}
