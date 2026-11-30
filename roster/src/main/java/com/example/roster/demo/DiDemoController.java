package com.example.roster.demo;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.roster.service.StudentService;

@RestController 
public class DiDemoController {

    private final GreetingService greetingService;
    private final GreetingService eveningGreetingService;
    private final StudentService studentService;

    public DiDemoController(GreetingService greetingService,
        @Qualifier("eveningGreetingService") GreetingService eveningGreetingService, StudentService studentService
    ) {
        this.greetingService = greetingService;
        this.eveningGreetingService = eveningGreetingService;
        this.studentService = studentService;
    }

    // http://localhost:8080/di?name=小林
    @GetMapping("/di")
    public String di(@RequestParam String name) {
        return greetingService.greet(name);
    }

    // http://localhost:8080/di/evening?name=小林
    @GetMapping("/di/evening")
    public String diEvening(@RequestParam String name) {
        return eveningGreetingService.greet(name);
    }

    // http://localhost:8080/di/students
    @GetMapping("/di/students")
    public String diStudent(){
        return "現在登録数" + studentService.findAll().size();
    }
}
