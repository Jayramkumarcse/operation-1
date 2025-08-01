package com.learningera.service;

import com.learningera.entity.Course;
import com.learningera.entity.User;
import com.learningera.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }

    public Optional<Course> findById(Long id) {
        return courseRepository.findById(id);
    }

    public Page<Course> findAll(Pageable pageable) {
        return courseRepository.findAll(pageable);
    }

    public Page<Course> findPublishedCourses(Pageable pageable) {
        return courseRepository.findPublishedCourses(pageable);
    }

    public Page<Course> findByInstructor(User instructor, Pageable pageable) {
        return courseRepository.findByInstructor(instructor, pageable);
    }

    public Page<Course> searchPublishedCourses(String query, Pageable pageable) {
        return courseRepository.searchPublishedCourses(query, pageable);
    }

    public Page<Course> findPublishedCoursesByCategory(String category, Pageable pageable) {
        return courseRepository.findPublishedCoursesByCategory(category, pageable);
    }

    public Page<Course> findPublishedCoursesByLevel(Course.Level level, Pageable pageable) {
        return courseRepository.findPublishedCoursesByLevel(level, pageable);
    }

    public Page<Course> findPublishedCoursesByPriceRange(BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        return courseRepository.findPublishedCoursesByPriceRange(minPrice, maxPrice, pageable);
    }

    public Page<Course> findFreeCourses(Pageable pageable) {
        return courseRepository.findFreeCourses(pageable);
    }

    public Page<Course> findMostPopularCourses(Pageable pageable) {
        return courseRepository.findMostPopularCourses(pageable);
    }

    public List<String> findAllCategories() {
        return courseRepository.findAllCategories();
    }

    public Course updateCourse(Long id, Course courseDetails) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        course.setTitle(courseDetails.getTitle());
        course.setDescription(courseDetails.getDescription());
        course.setFullDescription(courseDetails.getFullDescription());
        course.setPrice(courseDetails.getPrice());
        course.setCategory(courseDetails.getCategory());
        course.setLevel(courseDetails.getLevel());
        course.setLanguage(courseDetails.getLanguage());
        course.setEstimatedDuration(courseDetails.getEstimatedDuration());
        course.setThumbnailImage(courseDetails.getThumbnailImage());

        return courseRepository.save(course);
    }

    public Course updateCourseStatus(Long id, Course.Status status) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        course.setStatus(status);
        return courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    public long countByStatus(Course.Status status) {
        return courseRepository.countByStatus(status);
    }

    public boolean canUserAccessCourse(User user, Course course) {
        // Admin and course instructor can always access
        if (user.getRole() == User.Role.ADMIN || course.getInstructor().equals(user)) {
            return true;
        }

        // Only published courses are accessible to students
        return course.getStatus() == Course.Status.PUBLISHED;
    }

    public boolean isUserEnrolledInCourse(User user, Course course) {
        return course.getEnrollments().stream()
                .anyMatch(enrollment -> enrollment.getStudent().equals(user) && 
                         enrollment.getStatus() == com.learningera.entity.Enrollment.Status.ACTIVE);
    }
}