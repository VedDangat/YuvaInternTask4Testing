package com.yuva.studentportal.repository;

import com.yuva.studentportal.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    List<Enrollment> findByStudentId(Long studentId);

    List<Enrollment> findByCourseId(Long courseId);

    boolean existsByStudentIdAndCourseId(Long studentId, Long courseId);

    long countByCourseId(Long courseId);

    long countByStudentId(Long studentId);

    @Query("""
           SELECT c.courseName, COUNT(e.id)
           FROM Enrollment e
           JOIN e.course c
           GROUP BY c.id, c.courseName
           ORDER BY COUNT(e.id) DESC
           """)
    List<Object[]> getCourseEnrollmentStatistics();

    @Query("""
           SELECT COUNT(e)
           FROM Enrollment e
           WHERE LOWER(e.status) = LOWER(:status)
           """)
    long countByStatus(@Param("status") String status);
}