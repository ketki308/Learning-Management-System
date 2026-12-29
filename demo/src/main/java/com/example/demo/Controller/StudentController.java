package com.example.demo.Controller;


import com.example.demo.Entity.Courses;
import com.example.demo.Entity.Enrollment;
import com.example.demo.Entity.Students;
import com.example.demo.Repository.CourseRepository;
import com.example.demo.Repository.EnrollmentRepository;
import com.example.demo.Service.EnrollmentService;
import com.example.demo.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/Student")
public class StudentController {

    private final StudentService studentService;
    private final CourseRepository courseRepository;
    private final EnrollmentService enrollmentService;
    public StudentController(StudentService studentService, CourseRepository courseRepository, EnrollmentService enrollmentService){
        this.studentService=studentService;
        this.courseRepository=courseRepository;
        this.enrollmentService=enrollmentService;
    }

    @PostMapping("/registration")
    public ResponseEntity<Students> makeAnAccount(@RequestParam String email, @RequestParam String userName){
        return ResponseEntity.ok(studentService.createAccount(email, userName));
    }

    @DeleteMapping("/deleteAccount")
    public ResponseEntity<Void> deleteTheAccount(@RequestParam Integer studentId){
        studentService.deleteAccount(studentId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("courses")
    public List<Courses> showAllCourses(){
        return courseRepository.allCourses();
    }

    @PostMapping("enroll")
    public ResponseEntity<Enrollment> enrollInTheCourse(@RequestParam Integer studentId,@RequestParam Integer courseId){
        return ResponseEntity.ok(enrollmentService.enrollInCourse(studentId,courseId));
    }
}
