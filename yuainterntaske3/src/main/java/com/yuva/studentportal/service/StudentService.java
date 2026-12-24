
package com.yuva.studentportal.service;

import com.yuva.studentportal.entity.Student;
import com.yuva.studentportal.repository.StudentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Search students by name, email or phone
    public List<Student> searchStudents(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return getAllStudents();
        }

        return studentRepository.searchStudents(keyword.trim());
    }

    // Find student by ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // Save or update student
    public Student saveStudent(Student student) {

        if (student.getName() == null ||
                student.getName().isBlank()) {
            throw new IllegalArgumentException(
                    "Student name is required."
            );
        }

        if (student.getEmail() == null ||
                student.getEmail().isBlank()) {
            throw new IllegalArgumentException(
                    "Student email is required."
            );
        }

        student.setName(student.getName().trim());
        student.setEmail(student.getEmail().trim());

        Optional<Student> existingStudent =
                studentRepository.findByEmail(student.getEmail());

        if (existingStudent.isPresent()) {

            if (student.getId() == null ||
                    !existingStudent.get().getId()
                            .equals(student.getId())) {

                throw new IllegalArgumentException(
                        "Email address already exists."
                );
            }
        }

        return studentRepository.save(student);
    }

    // Delete student
    public void deleteStudent(Long id) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Student not found."
                        ));

        studentRepository.delete(student);
    }

    // Get total number of students
    public long getTotalStudents() {
        return studentRepository.count();
    }
}
