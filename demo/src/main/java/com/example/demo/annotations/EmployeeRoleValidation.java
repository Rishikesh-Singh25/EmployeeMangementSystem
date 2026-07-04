//package com.example.demo.annotations;
//import jakarta.validation.Payload;
//
//import java.lang.annotation.ElementType;
//import  java.lang.annotation.Retention;
//import java.lang.annotation.RetentionPolicy;
//import java.lang.annotation.Target;
//
//@Retention(RetentionPolicy.RUNTIME)
//@Target ({
//    ElementType.FIELD,
//    ElementType.PARAMETER
//})
//public @interface EmployeeRoleValidation {
//    String message() default "roll of employee can either be user or admin";
//            Class<?>[] groups() default {};
//
//    Class<?>[] group() default {};
//
//    Class<? extends Payload>[] payload() default {};
//}
