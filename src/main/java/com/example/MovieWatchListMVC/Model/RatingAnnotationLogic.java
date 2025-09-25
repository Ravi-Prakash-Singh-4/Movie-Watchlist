package com.example.MovieWatchListMVC.Model;

import jakarta.validation.Constraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class RatingAnnotationLogic implements ConstraintValidator<Rating,Float> {
        @Override
    public boolean isValid(Float value, ConstraintValidatorContext constraintValidatorContext) {
        return value>2 && value<=10;
    }
}
