package com.example.demo.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="Enrollment")
@Getter
@Setter
@NoArgsConstructor
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name="studentEnrolled",nullable = false)
    private Students student;

    @ManyToOne
    @JoinColumn(name="enrolledCourse",nullable = false)
    private Courses course;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status= Status.INCOMPLETE;

    public Enrollment(Students student,Courses course){
        this.student=student;
        this.course=course;
    }

    public enum Status{
        INCOMPLETE,
        COMPLETE
    }
}
