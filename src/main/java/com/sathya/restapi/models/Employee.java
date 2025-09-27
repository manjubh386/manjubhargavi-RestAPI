package com.sathya.restapi.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;

import lombok.NoArgsConstructor;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;




@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Name cannot be blank")
    @Size(min = 3, max = 50, message = "Name must be between 3 and 50 characters")
    private String name;

    @Min(value = 0, message = "Salary must be at least 1000")
    @Max(value = 0, message = "Salary must not exceed 1,000,000")
    private double salary;

    @NotBlank(message = "Department cannot be blank")
    private String dept;

    @NotBlank(message = "Gender is required")
    @Pattern(regexp = "Male|Female|Other", message = "Gender must be Male, Female, or Other")
    private String gender;

    @PositiveOrZero(message = "Bonus must be zero or positive")
    private double bonus;

    @PositiveOrZero(message = "PF must be zero or positive")
    private double pf;

    @DecimalMin(value = "0.0", message = "Tax must be at least 0")
    @DecimalMax(value = "50.0", message = "Tax cannot be more than 50%")
    private double tax;
}
