package com.spring.personas.main.exceptions.customs;

public class ConflictException extends RuntimeException{

    public ConflictException(){
        super();
    }

    public ConflictException(String message){
        super(message);
    }
}