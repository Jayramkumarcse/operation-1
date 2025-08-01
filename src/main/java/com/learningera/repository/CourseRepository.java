package com.learningera.repository;

import com.learningera.entity.Course;
import com.learningera.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    
    @Query("SELECT c FROM Course c WHERE c.status = 'PUBLISHED'")
    Page<Course> findPublishedCourses(Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE c.instructor = :instructor")
    Page<Course> findByInstructor(@Param("instructor") User instructor, Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE c.status = 'PUBLISHED' AND " +
           "LOWER(c.title) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(c.description) LIKE LOWER(CONCAT('%', :query, '%')) OR " +
           "LOWER(c.category) LIKE LOWER(CONCAT('%', :query, '%'))")
    Page<Course> searchPublishedCourses(@Param("query") String query, Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE c.status = 'PUBLISHED' AND c.category = :category")
    Page<Course> findPublishedCoursesByCategory(@Param("category") String category, Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE c.status = 'PUBLISHED' AND c.level = :level")
    Page<Course> findPublishedCoursesByLevel(@Param("level") Course.Level level, Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE c.status = 'PUBLISHED' AND c.price BETWEEN :minPrice AND :maxPrice")
    Page<Course> findPublishedCoursesByPriceRange(@Param("minPrice") BigDecimal minPrice, 
                                                  @Param("maxPrice") BigDecimal maxPrice, 
                                                  Pageable pageable);
    
    @Query("SELECT c FROM Course c WHERE c.status = 'PUBLISHED' AND c.price = 0")
    Page<Course> findFreeCourses(Pageable pageable);
    
    @Query("SELECT DISTINCT c.category FROM Course c WHERE c.status = 'PUBLISHED' AND c.category IS NOT NULL")
    List<String> findAllCategories();
    
    @Query("SELECT COUNT(c) FROM Course c WHERE c.status = :status")
    long countByStatus(@Param("status") Course.Status status);
    
    @Query("SELECT c FROM Course c ORDER BY SIZE(c.enrollments) DESC")
    Page<Course> findMostPopularCourses(Pageable pageable);
}