package com.yuva.studentportal.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "results")
public class Result {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    private String subject;

    private Double marks;

    private Double totalMarks;

    private String grade;

    private String semester;

    public Result() {
    }

    public Result(Student student, String subject,
                  Double marks, Double totalMarks,
                  String semester) {
        this.student = student;
        this.subject = subject;
        this.marks = marks;
        this.totalMarks = totalMarks;
        this.semester = semester;
        calculateGrade();
    }

    public void calculateGrade() {

        if (marks == null || totalMarks == null || totalMarks <= 0) {
            grade = "Not Available";
            return;
        }

        double percentage = (marks / totalMarks) * 100;

        if (percentage >= 90) {
            grade = "A+";
        } else if (percentage >= 80) {
            grade = "A";
        } else if (percentage >= 70) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 40) {
            grade = "D";
        } else {
            grade = "Fail";
        }
    }

    @PrePersist
    @PreUpdate
    public void updateGrade() {
        calculateGrade();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public Double getMarks() {
        return marks;
    }

    public void setMarks(Double marks) {
        this.marks = marks;
        calculateGrade();
    }

    public Double getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(Double totalMarks) {
        this.totalMarks = totalMarks;
        calculateGrade();
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }
}
