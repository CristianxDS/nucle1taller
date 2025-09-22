package com.colegio.notaspro.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
public class Grade {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne @NotNull
    private Student student;

    @ManyToOne @NotNull
    private Subject subject;

    @ManyToOne @NotNull
    private Professor professor;

    @Min(0) @Max(100)
    private Double score;

    private LocalDate fecha;

    // Verificación por rector
    private boolean verified;

    public Grade() { this.fecha = LocalDate.now(); }

    @Transient
    public boolean isApproved() {
        return score != null && score >= 70.0;
    }

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
    public Subject getSubject() { return subject; }
    public void setSubject(Subject subject) { this.subject = subject; }
    public Professor getProfessor() { return professor; }
    public void setProfessor(Professor professor) { this.professor = professor; }
    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }
}
