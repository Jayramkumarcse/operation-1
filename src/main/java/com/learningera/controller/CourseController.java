package com.learningera.controller;

import com.learningera.entity.Course;
import com.learningera.entity.User;
import com.learningera.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CourseController {

    @Autowired
    private CourseService courseService;

    // Public endpoints
    @GetMapping("/public")
    public ResponseEntity<Page<Course>> getPublishedCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            @RequestParam(defaultValue = "createdAt") String sortBy,
            @RequestParam(defaultValue = "desc") String sortDir) {
        
        Sort sort = sortDir.equalsIgnoreCase("desc") ? 
                   Sort.by(sortBy).descending() : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        
        Page<Course> courses = courseService.findPublishedCourses(pageable);
        return ResponseEntity.ok(courses);
    }

    @GetMapping("/public/search")
    public ResponseEntity<Page<Course>> searchCourses(
            @RequestParam String query,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> courses = courseService.searchPublishedCourses(query, pageable);
        return ResponseEntity.ok(courses);
    }

    @GetMapping("/public/categories")
    public ResponseEntity<List<String>> getCategories() {
        List<String> categories = courseService.findAllCategories();
        return ResponseEntity.ok(categories);
    }

    @GetMapping("/public/category/{category}")
    public ResponseEntity<Page<Course>> getCoursesByCategory(
            @PathVariable String category,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> courses = courseService.findPublishedCoursesByCategory(category, pageable);
        return ResponseEntity.ok(courses);
    }

    @GetMapping("/public/free")
    public ResponseEntity<Page<Course>> getFreeCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> courses = courseService.findFreeCourses(pageable);
        return ResponseEntity.ok(courses);
    }

    @GetMapping("/public/popular")
    public ResponseEntity<Page<Course>> getPopularCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size) {
        
        Pageable pageable = PageRequest.of(page, size);
        Page<Course> courses = courseService.findMostPopularCourses(pageable);
        return ResponseEntity.ok(courses);
    }

    @GetMapping("/public/{id}")
    public ResponseEntity<Course> getCourseById(@PathVariable Long id) {
        Course course = courseService.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        
        if (course.getStatus() != Course.Status.PUBLISHED) {
            throw new RuntimeException("Course not available");
        }
        
        return ResponseEntity.ok(course);
    }

    // Authenticated endpoints
    @GetMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Course> getCourseDetails(@PathVariable Long id, Authentication authentication) {
        Course course = courseService.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        
        User user = (User) authentication.getPrincipal();
        
        if (!courseService.canUserAccessCourse(user, course)) {
            throw new RuntimeException("Access denied");
        }
        
        return ResponseEntity.ok(course);
    }

    @PostMapping
    @PreAuthorize("hasRole('INSTRUCTOR') or hasRole('ADMIN')")
    public ResponseEntity<Course> createCourse(@Valid @RequestBody Course course, Authentication authentication) {
        User instructor = (User) authentication.getPrincipal();
        course.setInstructor(instructor);
        
        Course savedCourse = courseService.createCourse(course);
        return ResponseEntity.ok(savedCourse);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('INSTRUCTOR') or hasRole('ADMIN')")
    public ResponseEntity<Course> updateCourse(@PathVariable Long id, 
                                             @Valid @RequestBody Course courseDetails,
                                             Authentication authentication) {
        Course course = courseService.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        
        User user = (User) authentication.getPrincipal();
        
        // Check if user is the instructor or admin
        if (user.getRole() != User.Role.ADMIN && !course.getInstructor().equals(user)) {
            throw new RuntimeException("Access denied");
        }
        
        Course updatedCourse = courseService.updateCourse(id, courseDetails);
        return ResponseEntity.ok(updatedCourse);
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('INSTRUCTOR') or hasRole('ADMIN')")
    public ResponseEntity<Course> updateCourseStatus(@PathVariable Long id, 
                                                   @RequestParam Course.Status status,
                                                   Authentication authentication) {
        Course course = courseService.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        
        User user = (User) authentication.getPrincipal();
        
        // Check if user is the instructor or admin
        if (user.getRole() != User.Role.ADMIN && !course.getInstructor().equals(user)) {
            throw new RuntimeException("Access denied");
        }
        
        Course updatedCourse = courseService.updateCourseStatus(id, status);
        return ResponseEntity.ok(updatedCourse);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('INSTRUCTOR') or hasRole('ADMIN')")
    public ResponseEntity<?> deleteCourse(@PathVariable Long id, Authentication authentication) {
        Course course = courseService.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        
        User user = (User) authentication.getPrincipal();
        
        // Check if user is the instructor or admin
        if (user.getRole() != User.Role.ADMIN && !course.getInstructor().equals(user)) {
            throw new RuntimeException("Access denied");
        }
        
        courseService.deleteCourse(id);
        return ResponseEntity.ok().body("Course deleted successfully");
    }

    @GetMapping("/my-courses")
    @PreAuthorize("hasRole('INSTRUCTOR') or hasRole('ADMIN')")
    public ResponseEntity<Page<Course>> getInstructorCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "12") int size,
            Authentication authentication) {
        
        User instructor = (User) authentication.getPrincipal();
        Pageable pageable = PageRequest.of(page, size);
        
        Page<Course> courses = courseService.findByInstructor(instructor, pageable);
        return ResponseEntity.ok(courses);
    }
}