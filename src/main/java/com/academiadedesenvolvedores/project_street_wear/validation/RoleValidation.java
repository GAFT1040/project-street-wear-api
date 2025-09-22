package com.academiadedesenvolvedores.project_street_wear.validation;

import com.academiadedesenvolvedores.project_street_wear.enums.Role;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.util.Arrays;

public class RoleValidation implements ConstraintValidator<ValidRole, Role> {

    @Override
    public boolean isValid(Role role, ConstraintValidatorContext context){
        return role != null && Arrays.asList(Role.values()).contains(role);
    }
}
