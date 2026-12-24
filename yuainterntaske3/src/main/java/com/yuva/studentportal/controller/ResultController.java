package com.yuva.studentportal.controller;

import com.yuva.studentportal.entity.Result;
import com.yuva.studentportal.entity.Student;
import com.yuva.studentportal.service.ResultService;
import com.yuva.studentportal.service.StudentService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/results")
public class ResultController {

    private final ResultService resultService;
    private final StudentService studentService;

    public ResultController(
            ResultService resultService,
            StudentService studentService) {

        this.resultService = resultService;
        this.studentService = studentService;
    }

    // Display all results
    @GetMapping
    public String listResults(Model model) {

        model.addAttribute(
                "results",
                resultService.getAllResults()
        );

        return "results/result-list";
    }

    // Display add result form
    @GetMapping("/add")
    public String addResultForm(Model model) {

        model.addAttribute("result", new Result());
        model.addAttribute(
                "students",
                studentService.getAllStudents()
        );

        return "results/result-form";
    }

    // Save or update result
    @PostMapping("/save")
    public String saveResult(
            @ModelAttribute("result") Result result,
            @RequestParam Long studentId,
            RedirectAttributes redirectAttributes) {

        try {
            Student student = studentService.getStudentById(studentId)
                    .orElseThrow(() ->
                            new IllegalArgumentException("Selected student not found!")
                    );

            result.setStudent(student);

            boolean isNew = result.getId() == null;

            resultService.saveResult(result);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    isNew
                            ? "Result saved successfully!"
                            : "Result updated successfully!"
            );

            return "redirect:/results";

        } catch (IllegalArgumentException exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );

            if (result.getId() == null) {
                return "redirect:/results/add";
            }

            return "redirect:/results/edit/" + result.getId();
        }
    }

    // Display edit result form
    @GetMapping("/edit/{id}")
    public String editResult(
            @PathVariable Long id,
            Model model,
            RedirectAttributes redirectAttributes) {

        return resultService.getResultById(id)
                .map(result -> {
                    model.addAttribute("result", result);
                    model.addAttribute(
                            "students",
                            studentService.getAllStudents()
                    );
                    return "results/result-form";
                })
                .orElseGet(() -> {
                    redirectAttributes.addFlashAttribute(
                            "errorMessage",
                            "Result not found!"
                    );
                    return "redirect:/results";
                });
    }

    // Delete result
    @PostMapping("/delete/{id}")
    public String deleteResult(
            @PathVariable Long id,
            RedirectAttributes redirectAttributes) {

        try {
            resultService.deleteResult(id);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Result deleted successfully!"
            );

        } catch (IllegalArgumentException exception) {

            redirectAttributes.addFlashAttribute(
                    "errorMessage",
                    exception.getMessage()
            );
        }

        return "redirect:/results";
    }
}