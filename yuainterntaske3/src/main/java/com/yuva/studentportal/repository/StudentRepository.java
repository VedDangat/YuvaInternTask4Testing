
package com.yuva.studentportal.repository;

import com.yuva.studentportal.entity.Student;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Find student using email
    Optional<Student> findByEmail(String email);

    // Check whether email already exists
    boolean existsByEmail(String email);

    // Check duplicate email while updating a student
    boolean existsByEmailAndIdNot(String email, Long id);

    // Search students by name
    List<Student> findByNameContainingIgnoreCase(String name);

    // Search students by email
    List<Student> findByEmailContainingIgnoreCase(String email);

    // Search students by name, email or phone
    @Query("SELECT s FROM Student s WHERE " +
            "LOWER(s.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(s.email) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(s.phone) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Student> searchStudents(@Param("keyword") String keyword);

}
