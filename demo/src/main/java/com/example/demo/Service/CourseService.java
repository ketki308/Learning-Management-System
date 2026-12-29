package com.example.demo.Service;


import com.example.demo.Entity.Courses;
import com.example.demo.Repository.CourseRepository;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;


import java.util.Optional;

@Service
public class CourseService {
    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository){
        this.courseRepository=courseRepository;
    }

    //Recommended approach: Standard JPA save
    public Courses createCourse(Integer courseNumber,String courseName){
        Courses course=new Courses(courseNumber,courseName);
        return courseRepository.save(course);
    }


    // Alternative approach: Using the custom @Query insert
//    @Transactional
//    public void createCourseWithQuery(Long courseId, String courseNumber, String courseName) {
//        courseRepository.insertCourseCustom(courseId, courseNumber, courseName);
//    }

    // Recommended approach: Built-in JpaRepository delete
    public void deleteCourse(Integer courseId){
        courseRepository.deleteById(courseId);
    }


//    // Alternative approach: Using custom @Query
//    @Transactional
//    public void deleteCourseWithQuery(Long courseId) {
//        courseRepository.deleteCourseByIdQuery(courseId);
//    }
//
//    // Deleting by courseNumber using custom @Query
//    @Transactional
//    public boolean deleteCourseByNumber(String courseNumber) {
//        int rowsDeleted = courseRepository.deleteByCourseNumber(courseNumber);
//        return rowsDeleted > 0;
//    }

    public Optional<Courses> searchCourseByName(String courseName){
//        Optional<Courses> courses=courseRepository.findByCourseName(courseName);
        return courseRepository.findByCourseName(courseName);
    }

//    public Optional<Courses> searchCourseById(Integer courseId){
//        Optional<Courses> courses=courseRepository.findById(courseId);
//        return courseRepository.findById(courseId);
//    }
}
