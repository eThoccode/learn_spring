package com.example.demo.entity.dto.response;

import java.util.List;

public class StudentResponse {

    private String studentname;

    private List<StudentPointResponse> subject;

    public StudentResponse(String studentName, List<StudentPointResponse> subject) {
        this.studentname = studentName;
        this.subject = subject;
    }

    public StudentResponse() {}

    public String getStudentname() {
        return studentname;
    }

    public void setStudentname(String studentname) {
        this.studentname = studentname;
    }

    public List<StudentPointResponse> getSubject() {
        return subject;
    }

    public void setSubject(List<StudentPointResponse> subject) {
        this.subject = subject;
    }
}
