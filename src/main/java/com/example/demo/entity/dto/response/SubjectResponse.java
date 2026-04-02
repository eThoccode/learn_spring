package com.example.demo.entity.dto.response;

import java.util.List;

public class SubjectResponse {

     private String subjectName;

     private List<SubjectPoinResponse> student;

    public SubjectResponse() {
    }

    public SubjectResponse(String subjectName, List<SubjectPoinResponse> student) {
        this.subjectName = subjectName;
        this.student = student;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public List<SubjectPoinResponse> getStudent() {
        return student;
    }

    public void setStudent(List<SubjectPoinResponse> student) {
        this.student = student;
    }
}
