package com.yuva.studentportal.service;

import com.yuva.studentportal.entity.Result;
import com.yuva.studentportal.repository.ResultRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ResultService {

    private final ResultRepository resultRepository;

    public ResultService(ResultRepository resultRepository) {
        this.resultRepository = resultRepository;
    }

    // Get all results
    public List<Result> getAllResults() {
        return resultRepository.findAll();
    }

    // Find result by ID
    public Optional<Result> getResultById(Long id) {
        return resultRepository.findById(id);
    }

    // Get results of a particular student
    public List<Result> getResultsByStudentId(Long studentId) {
        return resultRepository.findByStudentId(studentId);
    }

    // Save or update result
    public Result saveResult(Result result) {

        if (result.getStudent() == null ||
                result.getStudent().getId() == null) {

            throw new IllegalArgumentException(
                    "Please select a student."
            );
        }

        if (result.getSubject() == null ||
                result.getSubject().isBlank()) {

            throw new IllegalArgumentException(
                    "Subject is required."
            );
        }

        if (result.getMarks() == null ||
                result.getTotalMarks() == null) {

            throw new IllegalArgumentException(
                    "Marks and total marks are required."
            );
        }

        if (result.getTotalMarks() <= 0) {

            throw new IllegalArgumentException(
                    "Total marks must be greater than zero."
            );
        }

        if (result.getMarks() < 0 ||
                result.getMarks() > result.getTotalMarks()) {

            throw new IllegalArgumentException(
                    "Marks must be between zero and total marks."
            );
        }

        // Calculate grade automatically
        result.calculateGrade();

        return resultRepository.save(result);
    }

    // Delete result
    public void deleteResult(Long id) {

        Result result = resultRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Result not found."
                        ));

        resultRepository.delete(result);
    }

    // Get total number of results
    public long getTotalResults() {
        return resultRepository.count();
    }
}
