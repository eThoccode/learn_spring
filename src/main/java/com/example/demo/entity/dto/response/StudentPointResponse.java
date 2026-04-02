package com.example.demo.entity.dto.response;

public class StudentPointResponse {

    private String subjectname;
    private Double point;

    public StudentPointResponse()
    {
    }
    public StudentPointResponse(String subjectname, Double point)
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

    public Double getPoint() {
        return point;
    }

    public void setPoint(Double point) {
        this.point = point;
    }
}
