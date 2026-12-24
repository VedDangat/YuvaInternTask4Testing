package com.yuva.studentportal.controller;

import com.yuva.studentportal.entity.Course;
import com.yuva.studentportal.service.CourseService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    // Display all courses
    @GetMapping
    public String listCourses(Model model) {

        model.addAttribute(
                "courses",
                courseService.getAllCourses()
        );

        return "courses/course-list";
    }

    // Display add course form
    @GetMapping("/add")
    public String addCourseForm(Model model) {

        model.addAttribute("course", new Course());

        return "courses/course-form";
    }

    // Save or update course
    @PostMapping("/save")
    public String saveCourse(
            @ModelAttribute("course") Course course,
            RedirectAttributes redirectAttributes) {

        try {
            boolean isNew = course.getId() == null;

            courseService.saveCourse(course);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    isNew
                            ? "Course added successfully!"
                            : "Course updated successfully!"
            );

            return "redirect:/courses";

        } catch (IllegalArgumentException exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );

            if (course.getId() == null) {
                return "redirect:/courses/add";
            }

            return "redirect:/courses/edit/" + course.getId();
        }
    }

    // Display edit course form
    @GetMapping("/edit/{id}")
    public String editCourse(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirectAttributes) {

        return courseService.getCourseById(id)
                .map(course -> {
                    model.addAttribute("course", course);
                    return "courses/course-form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute(
                            "errorMessage",
                            "Course not found!"
                    );
                    return "redirect:/courses";
                });
    }

    // Delete course
    @PostMapping("/delete/{id}")
    public String deleteCourse(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            courseService.deleteCourse(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Course deleted successfully!"
            );

        } catch (IllegalArgumentException exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );
        }

        return "redirect:/courses";
    }
}