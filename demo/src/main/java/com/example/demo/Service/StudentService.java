package com.example.demo.Service;


import com.example.demo.Entity.Students;
import com.example.demo.Repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository){
        this.studentRepository=studentRepository;
    }

    public Students createAccount(String email,String studentName){
        Students students=new Students(email,studentName);
        return studentRepository.save(students);
    }

    public void deleteAccount(Integer studentId){

        studentRepository.deleteById(studentId);
    }



}
