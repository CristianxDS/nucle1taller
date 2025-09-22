package com.colegio.notaspro.repository;
import com.colegio.notaspro.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Long> {


}
