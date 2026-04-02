package com.example.demo.entity.dto.response;

public class SubjectPoinResponse {

    private String studentName;

    private Double point;

    public SubjectPoinResponse(){
    }

    public SubjectPoinResponse(String studentName, Double point) {
        this.studentName = studentName;
        this.point = point;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public Double getPoint() {
        return point;
    }

    public void setPoint(Double point) {
        this.point = point;
    }
}
