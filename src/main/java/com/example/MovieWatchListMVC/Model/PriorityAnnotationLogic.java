package com.example.MovieWatchListMVC.Model;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PriorityAnnotationLogic implements ConstraintValidator<Priority,String> {

    public boolean isValid(String value , ConstraintValidatorContext context){
        String val= value.trim().toLowerCase();
        return val.length()==1 && "lmh".contains(val) || val.equals("low") || val.equals("high") || val.equals("medium");
    }
}
