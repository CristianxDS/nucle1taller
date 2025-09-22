package com.colegio.notaspro.services;

import com.colegio.notaspro.models.Rector;
import com.colegio.notaspro.repository.RectorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RectorService {
    private final RectorRepository repo;
    public RectorService(RectorRepository repo) { this.repo = repo; }
    public List<Rector> list() { return repo.findAll(); }
    public Rector save(Rector e) { return repo.save(e); }
    public Rector get(Long id) { return repo.findById(id).orElseThrow(); }
    public void delete(Long id) { repo.deleteById(id); }
}
