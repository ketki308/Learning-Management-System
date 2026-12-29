package com.example.demo.Controller;


import com.example.demo.Entity.Courses;
import com.example.demo.Service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/Instructor")
public class InstructorController {

    private final CourseService courseService;

    public InstructorController(CourseService courseService){
        this.courseService=courseService;
    }

    @PostMapping("/makeCourse")
    public ResponseEntity<Courses> createNewCourse(
            @Valid @RequestParam int courseNumber,
            @RequestParam String courseName
    ){
        return ResponseEntity.ok(courseService.createCourse(courseNumber,courseName));
    }

    @DeleteMapping("/deleteCourse")
    public ResponseEntity<Void> deleteTheCourse(
            @RequestParam Integer courseId
    ){
        courseService.deleteCourse(courseId);
        return ResponseEntity.noContent().build();
    }

}
