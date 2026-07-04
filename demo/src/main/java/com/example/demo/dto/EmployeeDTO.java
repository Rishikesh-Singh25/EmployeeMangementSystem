package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.*;
//import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class EmployeeDTO {
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;

    @Email(message = "Email should be valid")
    private String email;

    @NotNull(message = "Age cannot be null")
    @Max(value =80, message = "Age cannot be greater than 80")
    @Min(value = 18, message = "Age cannot be less than 18")
    private Integer age;

    @PastOrPresent(message = "Date of joining cannot be in the future")
    private LocalDate dateOfJoining;

    @NotBlank(message = "Role cannot be empty")
    @Pattern(regexp = "^(Admin|User|Manager)$", message = "Role must be either Admin, User, or Manager")
    private String role;

    @NotNull(message = "Salary cannot be null")
    @Positive(message = "Salary must be a positive number")
    @Digits(integer = 10, fraction = 2, message = "Salary must be a valid monetary amount")
    private Double salary;

    @JsonProperty("isActive")
    private Boolean isActive;

}

