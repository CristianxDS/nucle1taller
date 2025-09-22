package com.colegio.notaspro.repository;
import com.colegio.notaspro.models.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface GradeRepository extends JpaRepository<Grade, Long> {
    List<Grade> findByStudent_Id(Long studentId);
    List<Grade> findByProfessor_Id(Long professorId);
}
