package com.yuva.studentportal;

import com.yuva.studentportal.entity.Student;
import com.yuva.studentportal.repository.StudentRepository;
import com.yuva.studentportal.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    private Student student;

    @BeforeEach
    void setUp() {
        student = new Student("Ved Dangat", "ved@example.com",
                "9876543210", 21, "Male", "Pune");
    }

    @Test
    void saveStudentWithValidDataSavesTrimmedValues() {
        when(studentRepository.findByEmail("ved@example.com"))
                .thenReturn(Optional.empty());
        when(studentRepository.save(any(Student.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Student saved = studentService.saveStudent(
                new Student("  Ved Dangat  ", "  ved@example.com  ",
                        "9876543210", 21, "Male", "Pune"));

        assertEquals("Ved Dangat", saved.getName());
        assertEquals("ved@example.com", saved.getEmail());
        verify(studentRepository).save(any(Student.class));
    }

    @Test
    void saveStudentRejectsBlankName() {
        student.setName(" ");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> studentService.saveStudent(student));

        assertEquals("Student name is required.", exception.getMessage());
        verify(studentRepository, never()).save(any());
    }

    @Test
    void saveStudentRejectsBlankEmail() {
        student.setEmail("");

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> studentService.saveStudent(student));

        assertEquals("Student email is required.", exception.getMessage());
        verify(studentRepository, never()).save(any());
    }

    @Test
    void saveStudentRejectsDuplicateEmail() {
        Student existing = new Student();
        existing.setId(10L);
        when(studentRepository.findByEmail("ved@example.com"))
                .thenReturn(Optional.of(existing));

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> studentService.saveStudent(student));

        assertEquals("Email address already exists.", exception.getMessage());
        verify(studentRepository, never()).save(any());
    }

    @Test
    void searchWithBlankKeywordReturnsAllStudents() {
        when(studentRepository.findAll()).thenReturn(List.of(student));

        List<Student> result = studentService.searchStudents("  ");

        assertEquals(1, result.size());
        verify(studentRepository).findAll();
        verify(studentRepository, never()).searchStudents(anyString());
    }

    @Test
    void searchWithKeywordTrimsAndUsesRepositorySearch() {
        when(studentRepository.searchStudents("Ved"))
                .thenReturn(List.of(student));

        List<Student> result = studentService.searchStudents(" Ved ");

        assertEquals(1, result.size());
        verify(studentRepository).searchStudents("Ved");
    }

    @Test
    void deleteStudentDeletesExistingStudent() {
        when(studentRepository.findById(1L)).thenReturn(Optional.of(student));

        studentService.deleteStudent(1L);

        verify(studentRepository).delete(student);
    }

    @Test
    void deleteStudentThrowsWhenStudentDoesNotExist() {
        when(studentRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(IllegalArgumentException.class,
                () -> studentService.deleteStudent(99L));

        verify(studentRepository, never()).delete(any());
    }
}
