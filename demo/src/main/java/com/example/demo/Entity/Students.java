package com.example.demo.Entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Students")
@Getter
@Setter
@NoArgsConstructor
public class Students {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer studentId;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String studentName;

    public Students(String email,String studentName){
        this.email=email;
        this.studentName=studentName;
    }

}
