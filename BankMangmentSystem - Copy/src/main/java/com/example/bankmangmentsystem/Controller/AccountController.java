package com.example.bankmangmentsystem.Controller;


import com.example.bankmangmentsystem.Api.ApiException;
import com.example.bankmangmentsystem.Api.ApiResponse;
import com.example.bankmangmentsystem.Model.Account;
import com.example.bankmangmentsystem.Model.Customer;
import com.example.bankmangmentsystem.Model.User;
import com.example.bankmangmentsystem.Service.AccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllAccounts() {
        return ResponseEntity.status(200).body(accountService.getAllAccounts());
    }

    @PostMapping("/add/{customerId}")
    public ResponseEntity<ApiResponse> addAccount(@AuthenticationPrincipal User user, @PathVariable Integer customerId , @RequestBody @Valid Account account) {
        accountService.addAccount(user.getId(),customerId, account);
        return ResponseEntity.status(200).body(new ApiResponse("Add Account Customer successfully"));

    }

    @PutMapping("/update/{customerId}")
    public ResponseEntity<ApiResponse> updateAccount(@AuthenticationPrincipal User user, @PathVariable Integer customerId, @RequestBody @Valid Account account) {
        accountService.updateAccount(user.getId(),customerId, account);
        return ResponseEntity.status(200).body(new ApiResponse("update Account Customer successfully"));
    }

    @DeleteMapping("delete/{accountId}")
    public ResponseEntity<ApiResponse> deleteAccount(@AuthenticationPrincipal User user ,@PathVariable Integer accountId) {
        accountService.deleteAccount(user.getId(),accountId);
        return ResponseEntity.status(200).body(new ApiResponse("deleted Account Customer successfully"));
    }

    @PutMapping("/active/{userId}/{accountId}")
    public ResponseEntity<?> activeAccount(@PathVariable Integer userId, @PathVariable Integer accountId) {
        accountService.activeBankAccount(userId, accountId);
        return ResponseEntity.status(200).body(new ApiResponse("Account activated"));
    }

    @PostMapping("/create/{userId}/{customerId}")
    public ResponseEntity<?> createAccount(@PathVariable Integer userId, @PathVariable Integer customerId, @RequestBody Account account) {
        accountService.createAccount(userId, customerId, account);
        return ResponseEntity.status(200).body(new ApiResponse("Account created"));
    }

    @GetMapping("/details/{userId}/{accountId}")
    public ResponseEntity<?> viewAccountDetails(@PathVariable Integer userId, @PathVariable Integer accountId) {
        return ResponseEntity.status(200).body(accountService.viewAccountDetails(userId, accountId));
    }

    @GetMapping("/my/{userId}")
    public ResponseEntity<?> myAccounts(@PathVariable Integer userId) {
        return ResponseEntity.status(200).body(accountService.myAccounts(userId));
    }


    @PutMapping("/deposit/{userId}/{accountId}/{amount}")
    public ResponseEntity deposit(@PathVariable Integer userId, @PathVariable Integer accountId, @PathVariable Double amount) {
        accountService.deposit(userId, accountId, amount);
        return ResponseEntity.ok(new ApiResponse("Deposit successful"));
    }






}
