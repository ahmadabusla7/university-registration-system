package com.ahmad.spring_demo.exception;

public class StudentNotFoundException extends RuntimeException{



    public StudentNotFoundException(String message) {
        super(message);
    }


}
