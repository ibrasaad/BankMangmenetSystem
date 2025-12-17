package com.example.bankmangmentsystem.Controller;


import com.example.bankmangmentsystem.Model.User;
import com.example.bankmangmentsystem.Service.AuthService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register/user")
    public void userRegister(@RequestBody @Valid User user) {
        authService.userRegister(user);
    }

    @PostMapping("/register/employee")
    public void employeeRegister(@RequestBody @Valid User user) {
        authService.employeeRegister(user);
    }

    @PostMapping("/register/admin")
    public void adminRegister(@RequestBody @Valid User user) {
        authService.adminRegister(user);
    }
}
