package com.example.bankmangmentsystem.DtoIn;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeRegisterDtoIn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;


    @NotEmpty
    @Size(min = 4 , max = 10)
    @Column(columnDefinition = "varchar(25) not null unique")
    private String username;

    @NotEmpty
    @Column(columnDefinition = "varchar(255) not null")
    @Size(min = 2 , max = 20)
    private String password;

    @NotEmpty
    @Email
    @Column(columnDefinition = "varchar(255) not null")
    private String email;

    @Pattern(regexp = "^(CUSTOMER|EMPLOYEE|ADMIN)$")
    @Column(columnDefinition = "varchar(255)")
    private String role;



    @NotEmpty
    @Column(columnDefinition = "varchar (255) not null")
    private String position;


    @PositiveOrZero
    @Column(columnDefinition = "Double  not null")
    private Double salary;
}
