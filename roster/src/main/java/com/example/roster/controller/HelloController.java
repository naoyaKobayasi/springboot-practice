package com.example.roster.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.ui.Model;

@Controller 
public class HelloController {

    // http://localhost:8080/hello
    @GetMapping("/hello")
    @ResponseBody
    public String hello(){
        return "Hello, SpringBoot";
    }

    // @GetMapping("/index")
    // public String index(){
    //     return "forward:/index.html";
    // }

    // http://localhost:8080/greet?name=山田
    @GetMapping("/greet")
    public String greet(@RequestParam String name, Model model) {
        model.addAttribute("name",name);
        return "greet";
    }

}
