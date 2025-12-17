package com.example.bankmangmentsystem.DtoIn;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerRegisterDtoIn {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @NotEmpty
    @Pattern(regexp = "^05\\d{10}$")
    @Column(columnDefinition = "varchar(40) not null")
    private  String phoneNumber;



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




}
