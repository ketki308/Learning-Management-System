package com.example.demo.Repository;

import com.example.demo.Entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Students,Integer> {

    Optional<Students> findById(Integer studentId);

    Optional<Students> findByEmail(String email);
}
