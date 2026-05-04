package com.rikkie.hcmk24cntt1_tranhoangthanh_005.model;

import java.time.LocalDate;

public class Student {
    private  Long id;
    private String fullName;
    private String studentCode;
    private LocalDate birthDate;
    private  String className;
    private Double averageScore;
    private String address;

    public Student() {
    }

    public Student(Long id, String fullName, String studentCode, LocalDate birthDate, String className, Double averageScore, String address) {
        this.id = id;
        this.fullName = fullName;
        this.studentCode = studentCode;
        this.birthDate = birthDate;
        this.className = className;
        this.averageScore = averageScore;
        this.address = address;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentCode() {
        return studentCode;
    }

    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public Double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(Double averageScore) {
        this.averageScore = averageScore;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
