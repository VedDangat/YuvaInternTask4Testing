package com.yuva.studentportal;

import com.yuva.studentportal.entity.Course;
import com.yuva.studentportal.repository.CourseRepository;
import com.yuva.studentportal.service.CourseService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @InjectMocks
    private CourseService courseService;

    @Test
    void saveCourseWithValidData() {
        Course course = new Course("Computer Science", "CSE101",
                "4 Years", "Computer course");
        when(courseRepository.findByCourseName("Computer Science"))
                .thenReturn(Optional.empty());
        when(courseRepository.findByCourseCode("CSE101"))
                .thenReturn(Optional.empty());
        when(courseRepository.save(course)).thenReturn(course);

        Course saved = courseService.saveCourse(course);

        assertSame(course, saved);
        verify(courseRepository).save(course);
    }

    @Test
    void saveCourseRejectsBlankName() {
        Course course = new Course(" ", "CSE101", "4 Years", "Description");

        assertThrows(IllegalArgumentException.class,
                () -> courseService.saveCourse(course));
        verify(courseRepository, never()).save(any());
    }

    @Test
    void saveCourseRejectsDuplicateName() {
        Course course = new Course("Computer Science", "CSE102",
                "4 Years", "Description");
        Course existing = new Course();
        existing.setId(5L);
        when(courseRepository.findByCourseName("Computer Science"))
                .thenReturn(Optional.of(existing));

        assertThrows(IllegalArgumentException.class,
                () -> courseService.saveCourse(course));
        verify(courseRepository, never()).save(any());
    }

    @Test
    void saveCourseRejectsDuplicateCode() {
        Course course = new Course("Computer Science", "CSE101",
                "4 Years", "Description");
        Course existing = new Course();
        existing.setId(5L);
        when(courseRepository.findByCourseName("Computer Science"))
                .thenReturn(Optional.empty());
        when(courseRepository.findByCourseCode("CSE101"))
                .thenReturn(Optional.of(existing));

        assertThrows(IllegalArgumentException.class,
                () -> courseService.saveCourse(course));
        verify(courseRepository, never()).save(any());
    }
}
