package com.yuva.studentportal.controller;

import com.yuva.studentportal.entity.Student;
import com.yuva.studentportal.service.StudentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Display all students or search results
    @GetMapping
    public String listStudents(
            @RequestParam(required = false, defaultValue = "") String keyword,
            Model model) {

        if (keyword.isBlank()) {
            model.addAttribute("students",
                    studentService.getAllStudents());
        } else {
            model.addAttribute("students",
                    studentService.searchStudents(keyword.trim()));
        }

        model.addAttribute("keyword", keyword);

        return "students/student-list";
    }

    // Display add student form
    @GetMapping("/add")
    public String addStudentForm(Model model) {

        model.addAttribute("student", new Student());

        return "students/student-form";
    }

    // Save new student or update existing student
    @PostMapping("/save")
    public String saveStudent(
            @ModelAttribute("student") Student student,
            RedirectAttributes redirectAttributes) {

        try {
            boolean isNew = student.getId() == null;

            studentService.saveStudent(student);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    isNew
                            ? "Student added successfully!"
                            : "Student updated successfully!"
            );

            return "redirect:/students";

        } catch (IllegalArgumentException exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );

            if (student.getId() == null) {
                return "redirect:/students/add";
            }

            return "redirect:/students/edit/" + student.getId();
        }
    }

    // Display edit student form
    @GetMapping("/edit/{id}")
    public String editStudent(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirectAttributes) {

        return studentService.getStudentById(id)
                .map(student -> {
                    model.addAttribute("student", student);
                    return "students/student-form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute(
                            "errorMessage",
                            "Student not found!"
                    );
                    return "redirect:/students";
                });
    }

    // Delete student
    @PostMapping("/delete/{id}")
    public String deleteStudent(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            studentService.deleteStudent(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Student deleted successfully!"
            );

        } catch (IllegalArgumentException exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );
        }

        return "redirect:/students";
    }
}