package com.yuva.studentportal;

import com.yuva.studentportal.entity.Result;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ResultGradeTest {

    @Test
    void calculatesGradeBoundaries() {
        assertEquals("A+", new Result(null, "Math", 90.0, 100.0, "1").getGrade());
        assertEquals("A", new Result(null, "Math", 80.0, 100.0, "1").getGrade());
        assertEquals("B", new Result(null, "Math", 70.0, 100.0, "1").getGrade());
        assertEquals("C", new Result(null, "Math", 60.0, 100.0, "1").getGrade());
        assertEquals("D", new Result(null, "Math", 40.0, 100.0, "1").getGrade());
        assertEquals("Fail", new Result(null, "Math", 39.0, 100.0, "1").getGrade());
    }
}
