package com.example.bankmangmentsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@Entity
@Setter
@Getter
@NoArgsConstructor
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty
    @Pattern(
            regexp = "^\\d{4}(-\\d{4}){3}$",
            message = "Bank account must be in the format xxxx-xxxx-xxxx-xxxx"
    )
    @Column(columnDefinition = "varchar(255) unique")
    private String accountNumber;


    @NotNull(message = "Balance is required")
    @PositiveOrZero(message = "Balance must be zero or positive")
    @Column(columnDefinition = "Double not null")
    private Double balance;


    private Boolean isActive;

    @ManyToOne
    private Customer customer;

}
