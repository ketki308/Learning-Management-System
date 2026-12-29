package com.example.demo.Repository;

import com.example.demo.Entity.Courses;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Courses,Integer> {


    Optional<Courses> findById(Integer courseId);

    Optional<Courses> findByCourseName(String courseName);

    List<Courses> allCourses();
//    makeCourse, deleteCourse, and modifyCourse are not valid derived Spring Data repository methods.
//    Declare custom operations with @Query or implement them in a service.
//    Optional<Courses> makeCourse(int courseId,int courseNumber,String courseName);
//    Optional<Courses> deleteCourse(int courseId,int courseNumber,String courseName);
//
//    Optional<Courses> modifyCourse(int courseId);
}
