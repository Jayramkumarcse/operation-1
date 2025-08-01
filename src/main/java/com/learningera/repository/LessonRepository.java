package com.learningera.repository;

import com.learningera.entity.Course;
import com.learningera.entity.Lesson;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LessonRepository extends JpaRepository<Lesson, Long> {
    
    @Query("SELECT l FROM Lesson l WHERE l.course = :course ORDER BY l.orderIndex ASC")
    List<Lesson> findByCourseOrderByOrderIndex(@Param("course") Course course);
    
    @Query("SELECT l FROM Lesson l WHERE l.course = :course AND l.isFree = true ORDER BY l.orderIndex ASC")
    List<Lesson> findFreeLessonsByCourse(@Param("course") Course course);
    
    @Query("SELECT COUNT(l) FROM Lesson l WHERE l.course = :course")
    int countByCourse(@Param("course") Course course);
    
    @Query("SELECT SUM(l.duration) FROM Lesson l WHERE l.course = :course")
    Integer getTotalDurationByCourse(@Param("course") Course course);
}