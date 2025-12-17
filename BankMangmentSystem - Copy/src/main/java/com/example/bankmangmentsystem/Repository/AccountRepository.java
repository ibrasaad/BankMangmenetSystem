package com.example.bankmangmentsystem.Repository;

import com.example.bankmangmentsystem.Model.Account;
import com.example.bankmangmentsystem.Model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AccountRepository extends JpaRepository<Account , Integer> {
    Account findAccountById(Integer id);

    List<Account> findAllByCustomer(Customer customer);
}
