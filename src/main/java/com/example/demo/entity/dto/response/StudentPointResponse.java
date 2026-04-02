package com.example.demo.entity.dto.response;

public class StudentPointResponse {

    private String subjectname;
    private double point;

    public StudentPointResponse()
    {
    }
    public StudentPointResponse(String subjectname, double point)
    {
        this.subjectname = subjectname;
        this.point = point;
    }

    public String getSubjectname() {
        return subjectname;
    }

    public void setSubjectname(String subjectname) {
        this.subjectname = subjectname;
    }

    public double getPoint() {
        return point;
    }

    public void setPoint(double point) {
        this.point = point;
    }
}
