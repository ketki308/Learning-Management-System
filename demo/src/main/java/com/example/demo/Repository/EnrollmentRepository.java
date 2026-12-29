package com.example.demo.Repository;

import com.example.demo.Entity.Enrollment;
import com.example.demo.Entity.Students;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment,Integer> {

    List<Enrollment> findByStatus(Enrollment.Status status);

//    Optional<Enrollment> findById(int id);
}
