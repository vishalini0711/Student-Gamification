package com.vishalini.Student_Service.exception;

public class StudentNotFound extends RuntimeException{
    public StudentNotFound(String message){
      super(message);
    }
}
