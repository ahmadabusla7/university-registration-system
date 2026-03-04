package com.ahmad.spring_demo.dto;

public class StudentDTO {

    private String name;
    private int age;


    public StudentDTO(){

    }

    public int getAge() {
        return age;
    }

    public String getName() {
        return name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setName(String name) {
        this.name = name;
    }
}
