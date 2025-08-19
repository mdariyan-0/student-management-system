package com.ariyan.springtestback.model;

public class CombinedResponse {

    private Student student;
    private StudentDTO dto;

    public CombinedResponse(Student student, StudentDTO dto) {
        this.student = student;
        this.dto = dto;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public StudentDTO getDto() {
        return dto;
    }

    public void setDto(StudentDTO dto) {
        this.dto = dto;
    }
}
