package com.colegio.notaspro.repository;
import com.colegio.notaspro.models.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProfessorRepository extends JpaRepository<Professor, Long> {

}
