package com.yuva.studentportal.service;

import com.yuva.studentportal.entity.Course;
import com.yuva.studentportal.repository.CourseRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    // Get all courses
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // Find course by ID
    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    // Save or update course
    public Course saveCourse(Course course) {

        if (course.getCourseName() == null ||
                course.getCourseName().isBlank()) {
            throw new IllegalArgumentException(
                    "Course name is required."
            );
        }

        // Check duplicate course name
        Optional<Course> existingName =
                courseRepository.findByCourseName(
                        course.getCourseName()
                );

        if (existingName.isPresent()) {

            if (course.getId() == null ||
                    !existingName.get().getId()
                            .equals(course.getId())) {

                throw new IllegalArgumentException(
                        "Course name already exists."
                );
            }
        }

        // Check duplicate course code
        if (course.getCourseCode() != null &&
                !course.getCourseCode().isBlank()) {

            Optional<Course> existingCode =
                    courseRepository.findByCourseCode(
                            course.getCourseCode()
                    );

            if (existingCode.isPresent()) {

                if (course.getId() == null ||
                        !existingCode.get().getId()
                                .equals(course.getId())) {

                    throw new IllegalArgumentException(
                            "Course code already exists."
                    );
                }
            }
        }

        return courseRepository.save(course);
    }

    // Delete course
    public void deleteCourse(Long id) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Course not found."
                        ));

        courseRepository.delete(course);
    }

    // Get total number of courses
    public long getTotalCourses() {
        return courseRepository.count();
    }
}
