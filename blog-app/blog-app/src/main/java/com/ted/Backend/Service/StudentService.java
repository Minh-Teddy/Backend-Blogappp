package com.ted.Backend.Service;

import com.ted.Backend.Dto.StudentDto;
import com.ted.Backend.Form.StudentCreateForm;
import com.ted.Backend.Form.StudentUpdateForm;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface StudentService {

    Page<StudentDto> findAll(Pageable pageable);

    StudentDto findById(Long id);

    StudentDto findByIdstudent(String idstudent);

    Page<StudentDto> findByName(String name, Pageable pageable);

    Page<StudentDto> findByClassname(String classname, Pageable pageable);

    StudentDto create(StudentCreateForm form);

    StudentDto update(Long id, StudentUpdateForm form);

    StudentDto updateByIdstudent(String idstudent, StudentUpdateForm form);


    void deleteById(Long id);
}
