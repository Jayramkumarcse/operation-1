package com.learningera.service;

import com.learningera.entity.Course;
import com.learningera.entity.Enrollment;
import com.learningera.entity.User;
import com.learningera.repository.EnrollmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    public Enrollment enrollStudent(User student, Course course) {
        // Check if already enrolled
        if (enrollmentRepository.existsByStudentAndCourse(student, course)) {
            throw new RuntimeException("Student is already enrolled in this course");
        }

        Enrollment enrollment = new Enrollment(student, course, course.getPrice());
        return enrollmentRepository.save(enrollment);
    }

    public Optional<Enrollment> findByStudentAndCourse(User student, Course course) {
        return enrollmentRepository.findByStudentAndCourse(student, course);
    }

    public Page<Enrollment> findByStudent(User student, Pageable pageable) {
        return enrollmentRepository.findByStudent(student, pageable);
    }

    public Page<Enrollment> findByCourse(Course course, Pageable pageable) {
        return enrollmentRepository.findByCourse(course, pageable);
    }

    public Page<Enrollment> findByStudentAndStatus(User student, Enrollment.Status status, Pageable pageable) {
        return enrollmentRepository.findByStudentAndStatus(student, status, pageable);
    }

    public Enrollment updateProgress(Long enrollmentId, Integer progress) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        enrollment.setProgress(progress);
        
        if (progress >= 100) {
            enrollment.markAsCompleted();
        }

        return enrollmentRepository.save(enrollment);
    }

    public void cancelEnrollment(Long enrollmentId) {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));

        enrollment.setStatus(Enrollment.Status.CANCELLED);
        enrollmentRepository.save(enrollment);
    }

    public boolean isStudentEnrolled(User student, Course course) {
        return enrollmentRepository.existsByStudentAndCourse(student, course);
    }

    public int getEnrollmentCount(Course course) {
        return enrollmentRepository.countByCourse(course);
    }

    public int getStudentEnrollmentCount(User student) {
        return enrollmentRepository.countByStudent(student);
    }
}