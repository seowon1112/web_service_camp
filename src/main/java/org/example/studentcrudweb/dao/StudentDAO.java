package org.example.studentcrudweb.dao;

import org.example.studentcrudweb.dto.StudentDTO;

import java.util.List;

public interface StudentDAO {
    List<StudentDTO> getAllStudents();
    StudentDTO getStudentById(int id);
    void insertStudent(StudentDTO dto);
    void updateStudent(StudentDTO dto);
    void deleteStudent(int id);
}
