package com.ted.Backend.Repository;

import com.ted.Backend.Entity.Subject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {
    
    Page<Subject> findAll(Pageable pageable);

    Page<Subject> findBySubjectnameContainingIgnoreCase(String subjectname, Pageable pageable);

    Optional<Subject> findByIdsubject(String idsubject);

    boolean existsByIdsubject(String idsubject);

}
