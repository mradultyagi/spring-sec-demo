package com.telusko.spring_sec_demo.controller;

import com.telusko.spring_sec_demo.model.student;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {
    List<student> students = new ArrayList<>(List.of(
            new student(1,"naveen","java"),
            new student(2,"kiran","blockchain")
    ));
    @GetMapping("students")
    public List<student> getStudents(){
        return students;
    }
    @GetMapping("csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }
    @PostMapping("students")
    public void addStudents(@RequestBody student student){
         students.add(student);
    }
}
