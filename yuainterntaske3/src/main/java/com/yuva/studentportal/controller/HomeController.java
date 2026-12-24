package com.yuva.studentportal.controller;

import com.yuva.studentportal.repository.StudentRepository;
import com.yuva.studentportal.repository.CourseRepository;
import com.yuva.studentportal.repository.ResultRepository;
import com.yuva.studentportal.repository.EnrollmentRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final ResultRepository resultRepository;
    private final EnrollmentRepository enrollmentRepository;

    public HomeController(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            ResultRepository resultRepository,
            EnrollmentRepository enrollmentRepository) {

        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.resultRepository = resultRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        // Main statistics
        long totalStudents = studentRepository.count();
        long totalCourses = courseRepository.count();
        long totalResults = resultRepository.count();

        long totalEnrollments = enrollmentRepository.count();

        // Average percentage
        Double averagePercentage =
                resultRepository.getOverallAveragePercentage();

        if (averagePercentage == null) {
            averagePercentage = 0.0;
        }

        // Grade distribution
        List<Object[]> gradeDistribution =
                resultRepository.getGradeDistribution();

        // Semester-wise performance
        List<Object[]> semesterPerformance =
                resultRepository.getSemesterPerformance();

        // Subject-wise performance
        List<Object[]> subjectPerformance =
                resultRepository.getSubjectPerformance();

        // Course-wise enrollment statistics
        List<Object[]> courseStatistics =
                enrollmentRepository.getCourseEnrollmentStatistics();

        // Recent academic results
        var recentResults = resultRepository.findRecentResults();

        // Dashboard model attributes
        model.addAttribute("totalStudents", totalStudents);
        model.addAttribute("totalCourses", totalCourses);
        model.addAttribute("totalResults", totalResults);
        model.addAttribute("totalEnrollments", totalEnrollments);

        model.addAttribute("averagePercentage",
                Math.round(averagePercentage * 10.0) / 10.0);

        model.addAttribute("gradeDistribution", gradeDistribution);
        model.addAttribute("semesterPerformance", semesterPerformance);
        model.addAttribute("subjectPerformance", subjectPerformance);
        model.addAttribute("courseStatistics", courseStatistics);
        model.addAttribute("recentResults", recentResults);

        return "dashboard";
    }
}