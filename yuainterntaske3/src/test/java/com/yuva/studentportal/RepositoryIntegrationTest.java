package com.yuva.studentportal;

import com.yuva.studentportal.entity.Student;
import com.yuva.studentportal.entity.Course;
import com.yuva.studentportal.repository.StudentRepository;
import com.yuva.studentportal.repository.CourseRepository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class RepositoryIntegrationTest {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    void savesAndFindsStudentByEmail() {
        Student student = new Student("Test Student", "test.student@example.com",
                "9000000000", 20, "Other", "Test City");

        studentRepository.saveAndFlush(student);

        Optional<Student> found =
                studentRepository.findByEmail("test.student@example.com");

        assertThat(found).isPresent();
        assertThat(found.get().getName()).isEqualTo("Test Student");
    }

    @Test
    void savesAndFindsCourseByName() {
        Course course = new Course("Testing Course", "TEST101",
                "6 Months", "Integration test course");

        courseRepository.saveAndFlush(course);

        Optional<Course> found =
                courseRepository.findByCourseName("Testing Course");

        assertThat(found).isPresent();
        assertThat(found.get().getCourseCode()).isEqualTo("TEST101");
    }

    @Test
    void deletesStudentFromDatabase() {
        Student student = new Student("Delete Me", "delete@example.com",
                "9111111111", 19, "Other", "Test City");
        Student saved = studentRepository.saveAndFlush(student);

        studentRepository.deleteById(saved.getId());
        studentRepository.flush();

        assertThat(studentRepository.findById(saved.getId())).isEmpty();
    }
}
