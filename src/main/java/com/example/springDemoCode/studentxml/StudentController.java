package com.example.springDemoCode.studentxml;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/xml/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }
    @GetMapping(produces = "application/xml")
    public Student getStudentXML() {
        return studentService.getStudentXML();
    }

    @PostMapping(consumes = "application/xml", produces = "application/xml")
    public Student addStudentXML(@RequestBody Student student) {
        return studentService.registerStudentXML(student);
    }
}
