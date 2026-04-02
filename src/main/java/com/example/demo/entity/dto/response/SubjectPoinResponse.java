package com.example.demo.entity.dto.response;

public class SubjectPoinResponse {

    private String studentName;

    private double point;

    public SubjectPoinResponse(){
    }

    public SubjectPoinResponse(String studentName, double point) {
        this.studentName = studentName;
        this.point = point;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public double getPoint() {
        return point;
    }

    public void setPoint(double point) {
        this.point = point;
    }
}
