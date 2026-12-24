package com.yuva.studentportal;

import com.yuva.studentportal.entity.Result;
import com.yuva.studentportal.entity.Student;
import com.yuva.studentportal.repository.ResultRepository;
import com.yuva.studentportal.service.ResultService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ResultServiceTest {

    @Mock
    private ResultRepository resultRepository;

    @InjectMocks
    private ResultService resultService;

    private Result validResult() {
        Student student = new Student();
        student.setId(1L);
        return new Result(student, "Mathematics", 85.0, 100.0, "Semester 1");
    }

    @Test
    void saveResultCalculatesGradeAndSaves() {
        Result result = validResult();
        when(resultRepository.save(result)).thenReturn(result);

        Result saved = resultService.saveResult(result);

        assertEquals("A", saved.getGrade());
        verify(resultRepository).save(result);
    }

    @Test
    void saveResultRejectsMissingStudent() {
        Result result = validResult();
        result.setStudent(null);

        assertThrows(IllegalArgumentException.class,
                () -> resultService.saveResult(result));
        verify(resultRepository, never()).save(any());
    }

    @Test
    void saveResultRejectsMissingStudentId() {
        Result result = validResult();
        result.getStudent().setId(null);

        assertThrows(IllegalArgumentException.class,
                () -> resultService.saveResult(result));
        verify(resultRepository, never()).save(any());
    }

    @Test
    void saveResultRejectsBlankSubject() {
        Result result = validResult();
        result.setSubject(" ");

        assertThrows(IllegalArgumentException.class,
                () -> resultService.saveResult(result));
        verify(resultRepository, never()).save(any());
    }

    @Test
    void saveResultRejectsZeroTotalMarks() {
        Result result = validResult();
        result.setTotalMarks(0.0);

        assertThrows(IllegalArgumentException.class,
                () -> resultService.saveResult(result));
        verify(resultRepository, never()).save(any());
    }

    @Test
    void saveResultRejectsMarksAboveTotal() {
        Result result = validResult();
        result.setMarks(110.0);

        assertThrows(IllegalArgumentException.class,
                () -> resultService.saveResult(result));
        verify(resultRepository, never()).save(any());
    }
}
