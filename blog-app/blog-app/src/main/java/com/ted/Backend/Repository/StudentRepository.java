package com.ted.Backend.Repository;

import com.ted.Backend.Entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Page<Student> findAll(Pageable pageable);

    Page<Student> findByNameContainingIgnoreCase(String name, Pageable pageable);

    Page<Student> findByClassname(String classname, Pageable pageable);

    Page<Student> findByGeneration(Integer generation, Pageable pageable);

    Optional<Student> findByIdstudent(String idstudent);

    boolean existsByIdstudent(String idstudent);

    boolean existsByEmail(String email);

}
