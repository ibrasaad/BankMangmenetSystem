package com.example.bankmangmentsystem.Controller;

import com.example.bankmangmentsystem.Api.ApiResponse;
import com.example.bankmangmentsystem.DtoIn.CustomerRegisterDtoIn;
import com.example.bankmangmentsystem.Model.Customer;
import com.example.bankmangmentsystem.Model.User;
import com.example.bankmangmentsystem.Service.CustomerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllCustomers() {
        return ResponseEntity.status(200).body(customerService.getAllCustomers());
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addCustomer(@AuthenticationPrincipal User user, @RequestBody @Valid CustomerRegisterDtoIn customerRegisterDtoIn) {
        customerService.addCustomer(user.getId(),customerRegisterDtoIn);
        return ResponseEntity.status(200).body(new ApiResponse("Add Customer successfully"));
    }

    @PutMapping("update/{customerId}")
    public ResponseEntity<ApiResponse> updateCustomer(@AuthenticationPrincipal User user , @PathVariable Integer customerId, @RequestBody @Valid CustomerRegisterDtoIn customerRegisterDtoIn) {
        customerService.updateCustomer(user.getId(),customerId, customerRegisterDtoIn);
        return ResponseEntity.status(200).body(new ApiResponse("update Customer successfully"));
    }

    @DeleteMapping("delete/{customerId}")
    public ResponseEntity<ApiResponse> deleteCustomer(@AuthenticationPrincipal User user , @PathVariable Integer customerId) {
        customerService.deleteCustomer(user.getId(),customerId);
        return ResponseEntity.status(200).body(new ApiResponse("delete Customer successfully"));
    }

}
