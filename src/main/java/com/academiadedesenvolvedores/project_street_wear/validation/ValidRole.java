package com.academiadedesenvolvedores.project_street_wear.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = RoleValidation.class)
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidRole {
    String message();
    Class<?>[] groups() default{};
    Class<? extends Payload>[] payload() default{};
}
