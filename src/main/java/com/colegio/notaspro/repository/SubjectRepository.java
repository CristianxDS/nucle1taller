package com.colegio.notaspro.repository;
import com.colegio.notaspro.models.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
public interface SubjectRepository extends JpaRepository<Subject, Long> { }
