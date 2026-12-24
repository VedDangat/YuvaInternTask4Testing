package com.yuva.studentportal.repository;

import com.yuva.studentportal.entity.Result;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResultRepository extends JpaRepository<Result, Long> {

    List<Result> findByStudentId(Long studentId);

    List<Result> findBySubjectContainingIgnoreCase(String subject);

    List<Result> findBySemester(String semester);

    long countByStudentId(Long studentId);

    long count();

    @Query("""
           SELECT AVG((r.marks * 100.0) / r.totalMarks)
           FROM Result r
           WHERE r.totalMarks > 0
           """)
    Double getOverallAveragePercentage();

    @Query("""
           SELECT r.grade, COUNT(r.id)
           FROM Result r
           GROUP BY r.grade
           ORDER BY r.grade
           """)
    List<Object[]> getGradeDistribution();

    @Query("""
           SELECT r.semester, AVG((r.marks * 100.0) / r.totalMarks)
           FROM Result r
           WHERE r.totalMarks > 0
           GROUP BY r.semester
           ORDER BY r.semester
           """)
    List<Object[]> getSemesterPerformance();

    @Query("""
           SELECT r.subject, AVG((r.marks * 100.0) / r.totalMarks)
           FROM Result r
           WHERE r.totalMarks > 0
           GROUP BY r.subject
           ORDER BY AVG((r.marks * 100.0) / r.totalMarks) DESC
           """)
    List<Object[]> getSubjectPerformance();

    @Query("""
           SELECT r
           FROM Result r
           JOIN FETCH r.student
           ORDER BY r.id DESC
           """)
    List<Result> findRecentResults();

    @Query("""
           SELECT COUNT(r)
           FROM Result r
           WHERE r.grade = :grade
           """)
    long countByGrade(@Param("grade") String grade);
}