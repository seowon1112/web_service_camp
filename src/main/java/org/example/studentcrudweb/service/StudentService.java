package org.example.studentcrudweb.service;

import org.example.studentcrudweb.dao.StudentDAO;
import org.example.studentcrudweb.dto.StudentDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentDAO dao;

    public List<StudentDTO> list() { return dao.getAllStudents(); }
    public StudentDTO detail(int id) { return dao.getStudentById(id); }
    public void insert(StudentDTO dto) { dao.insertStudent(dto); }
    public void update(StudentDTO dto) { dao.updateStudent(dto); }
    public void delete(int id) { dao.deleteStudent(id); }
}
