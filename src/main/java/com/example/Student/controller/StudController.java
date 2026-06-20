package com.example.Student.controller;

import com.example.Student.entity.Stud;
import com.example.Student.service.StudServiceImp;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudController {

    private final StudServiceImp ser;

    public StudController(StudServiceImp ser) {
        this.ser = ser;
    }

    @GetMapping("/")
    public String home() {
        return "home";
    }

    @PostMapping("/save")
    public String saveStud(Stud s) {
        ser.addstud(s);
        return "register";
    }

    @GetMapping("/addSt")
    public String addStud(Model m) {
        m.addAttribute("student", new Stud());
        return "studentform";
    }

    @GetMapping("/viewSt")
    public String viewStud(Model m) {
        m.addAttribute("students", ser.getAllStud());
        return "studentlist";
    }
}