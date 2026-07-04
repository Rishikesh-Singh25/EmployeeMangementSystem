//package com.example.demo.annotations;
//
//import java.util.List;
//import jakarta.validation.ConstraintValidator;
//import jakarta.validation.ConstraintValidatorContext;
//
//public class EmployeeRoleValidator implements  ConstraintsValidator<EmployeeRoleValidation,String> {
//    @Override
//    public boolean isValid(String s, ConstraintsValidatorContext constraintsValidatorContext) {
//        List<String> roles = List.of("user","admin");
//        return roles.contains(inputRole);
//    }
//
//
//}
