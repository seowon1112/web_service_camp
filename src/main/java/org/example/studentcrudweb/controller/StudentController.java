package org.example.studentcrudweb.controller;

import org.example.studentcrudweb.dto.StudentDTO;
import org.example.studentcrudweb.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("students", service.list());
        return "student_list";
    }

    @GetMapping("/form")
    public String form(@RequestParam(required = false) Integer id, Model model) {
        if (id != null) {
            model.addAttribute("student", service.detail(id));
        }
        return "student_form";
    }

    // src/main/java/org/example/studentcrudweb/controller/StudentController.java
    @PostMapping("/save")
    public String save(StudentDTO dto) {
        if (dto.getId() == null) service.insert(dto);
        else service.update(dto);
        return "redirect:/student/list";
    }

    @GetMapping("/delete")
    public String delete(@RequestParam int id) {
        service.delete(id);
        return "redirect:/student/list";
    }
}
