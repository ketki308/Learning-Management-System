package com.example.demo.Service;

import com.example.demo.Entity.Courses;
import com.example.demo.Entity.Enrollment;
import com.example.demo.Entity.Students;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.EnrollmentRepository;
import com.example.demo.Repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    public EnrollmentService(EnrollmentRepository enrollmentRepository,StudentRepository studentRepository,CourseRepository courseRepository){
        this.enrollmentRepository=enrollmentRepository;
        this.studentRepository=studentRepository;
        this.courseRepository=courseRepository;
    }

    public Enrollment enrollInCourse(Integer st, Integer cr){
        Students student=studentRepository.findById(st)
                .orElseThrow(()->new RuntimeException("Incorrect student Id"));
        Courses course=courseRepository.findById(cr)
                .orElseThrow(()->new RuntimeException("Incorrect course Id"));
        return enrollmentRepository.save(new Enrollment(student,course));
    }
}
