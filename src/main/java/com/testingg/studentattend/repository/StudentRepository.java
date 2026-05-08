package com.testingg.studentattend.repository;

import com.testingg.studentattend.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
