package com.example.roster.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.roster.service.StudentService;
import com.example.roster.entity.Student;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @ModelAttribute("departments")
    public List<String> departments() {
        return List.of("情報工学科","電子工学科","機械工学科","経営情報科");
    }

    // 一覧表示 GET /students
    @GetMapping
    public String list(Model model) {
        model.addAttribute("students",studentService.findAll());
        return "students/list";
    }

    // 詳細 GET /students/1,2,3
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("student",studentService.findById(id));
        return "students/detail";
    }

    // 登録フォーム GET /students/new
    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("student",new Student());
        return "students/form";
    }

}
