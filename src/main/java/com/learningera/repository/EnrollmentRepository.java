package com.learningera.repository;

import com.learningera.entity.Course;
import com.learningera.entity.Enrollment;
import com.learningera.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    
    @Query("SELECT e FROM Enrollment e WHERE e.student = :student")
    Page<Enrollment> findByStudent(@Param("student") User student, Pageable pageable);
    
    @Query("SELECT e FROM Enrollment e WHERE e.course = :course")
    Page<Enrollment> findByCourse(@Param("course") Course course, Pageable pageable);
    
    @Query("SELECT e FROM Enrollment e WHERE e.student = :student AND e.course = :course")
    Optional<Enrollment> findByStudentAndCourse(@Param("student") User student, @Param("course") Course course);
    
    @Query("SELECT COUNT(e) FROM Enrollment e WHERE e.course = :course")
    int countByCourse(@Param("course") Course course);
    
    @Query("SELECT COUNT(e) FROM Enrollment e WHERE e.student = :student")
    int countByStudent(@Param("student") User student);
    
    @Query("SELECT e FROM Enrollment e WHERE e.student = :student AND e.status = :status")
    Page<Enrollment> findByStudentAndStatus(@Param("student") User student, 
                                           @Param("status") Enrollment.Status status, 
                                           Pageable pageable);
    
    boolean existsByStudentAndCourse(User student, Course course);
}