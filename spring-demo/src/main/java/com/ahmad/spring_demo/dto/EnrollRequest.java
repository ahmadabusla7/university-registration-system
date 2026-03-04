package com.ahmad.spring_demo.dto;
import jakarta.validation.constraints.NotBlank;

public class EnrollRequest {
    private int studentId;
    private int courseId;

    @NotBlank(message = "semester is required")
    private String semester;

    public EnrollRequest() {}

    public int getStudentId() { return studentId; }
    public int getCourseId() { return courseId; }
    public String getSemester() { return semester; }

    public void setStudentId(int studentId) { this.studentId = studentId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }
    public void setSemester(String semester) { this.semester = semester; }
}