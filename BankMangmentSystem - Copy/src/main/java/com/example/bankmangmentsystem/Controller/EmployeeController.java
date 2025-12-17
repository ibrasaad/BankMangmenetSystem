package com.example.bankmangmentsystem.Controller;

import com.example.bankmangmentsystem.Api.ApiResponse;
import com.example.bankmangmentsystem.DtoIn.EmployeeRegisterDtoIn;
import com.example.bankmangmentsystem.Model.Employee;
import com.example.bankmangmentsystem.Model.User;
import com.example.bankmangmentsystem.Service.EmployeeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
@RequiredArgsConstructor
public class EmployeeController {

    private final EmployeeService employeeService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllEmployees() {
        return ResponseEntity.status(200).body(employeeService.getAllEmployees());
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addEmployee(@AuthenticationPrincipal User user , @RequestBody @Valid EmployeeRegisterDtoIn employeeRegisterDtoIn) {
        employeeService.addEmployee(user.getId(),employeeRegisterDtoIn);
        return ResponseEntity.status(200).body(new ApiResponse("Add Employee successfully"));
    }

    @PutMapping("update/{employeeId}")
    public ResponseEntity<ApiResponse> updateEmployee(@AuthenticationPrincipal User user ,@PathVariable Integer employeeId, @RequestBody @Valid EmployeeRegisterDtoIn employeeRegisterDtoIn) {
        employeeService.updateEmployee(user.getId(), employeeId, employeeRegisterDtoIn);
        return ResponseEntity.status(200).body(new ApiResponse("update Employee successfully"));
    }

    @DeleteMapping("/delete/{employeeId}")
    public ResponseEntity<ApiResponse> deleteEmployee(@AuthenticationPrincipal User user , @PathVariable Integer employeeId ) {
        employeeService.deleteEmployee(user.getId(),employeeId);
        return ResponseEntity.status(200).body(new ApiResponse("delete Employee successfully"));
    }
}

