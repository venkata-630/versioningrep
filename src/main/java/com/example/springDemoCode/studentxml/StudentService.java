package com.example.springDemoCode.studentxml;

import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public Student getStudentXML() {
        return new Student(5, "Gopi", "Spring Boot XML Only");
    }

    public Student registerStudentXML(Student student) {
        student.setCourse(student.getCourse() + " (XML Registered)");
        return student;
    }
}
