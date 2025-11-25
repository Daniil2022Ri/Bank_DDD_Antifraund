package com.bank.authorization.utils.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = ValidatorUniqueProfile.class)
public @interface ValidUniqueProfile {
    String message() default "Valid error";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
