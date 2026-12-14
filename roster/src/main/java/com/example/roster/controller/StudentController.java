package com.example.roster.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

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

    // 登録実行 POST /students
    @PostMapping
    public String create(@Validated @ModelAttribute("student") Student student, BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "students/form";
        }
        studentService.create(student);
        redirectAttributes.addFlashAttribute("message",student.getName() + "さんを登録しました");
        return "redirect:/students";
    }

}
