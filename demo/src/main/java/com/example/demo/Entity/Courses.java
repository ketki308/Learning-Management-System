package com.example.demo.Entity;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="Courses")
@Setter
@Getter
@NoArgsConstructor
//Lombok is present in the POM, so the annotations on Students and Courses should resolve.
// Enrollment still has no accessors, which may make it awkward to use from services, and Courses has an unused JsonAnyGetter import.
public class Courses {

//    @Id declares courseId as the entity’s primary key.
//@GeneratedValue(strategy = GenerationType.IDENTITY) additionally tells JPA that the database should generate that primary-key value
//typically using MySQL AUTO_INCREMENT.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer courseId;

    @Min(value = 1, message = "The course Number can't be zero or negative")
    @Column(unique = true,nullable = false)
    private Integer courseNumber;

    @NotBlank(message = "Course name is required")
    @Column(unique = true,nullable = false)
    private String courseName;

    public Courses(Integer courseNumber, String courseName) {
        this.courseNumber=courseNumber;
        this.courseName=courseName;
    }
}
