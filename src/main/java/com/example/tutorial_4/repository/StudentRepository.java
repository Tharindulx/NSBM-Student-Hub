package com.example.tutorial_4.repository;


import com.example.tutorial_4.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
