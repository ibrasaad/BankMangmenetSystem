package com.example.bankmangmentsystem.Service;

import com.example.bankmangmentsystem.Api.ApiException;
import com.example.bankmangmentsystem.Model.Account;
import com.example.bankmangmentsystem.Model.Customer;
import com.example.bankmangmentsystem.Model.User;
import com.example.bankmangmentsystem.Repository.AccountRepository;
import com.example.bankmangmentsystem.Repository.AuthRepository;
import com.example.bankmangmentsystem.Repository.CustomerRepository;
import com.example.bankmangmentsystem.Repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Service
@AllArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final CustomerRepository customerRepository;
    private final AuthRepository authRepository;

    public List<Account> getAllAccounts(){
        return accountRepository.findAll();
    }





    public void addAccount(Integer userId ,Integer customerId,Account account){
      Customer customer =  customerRepository.findCustomerById(customerId);
      User user = authRepository.findUserById(userId);

      if(customer == null){
          throw new ApiException(" Account Not found ");
      }
      if(user == null){
          throw new ApiException(" User Not found ");
      }
      if(customer.getUser().getId()!=userId){
          throw new ApiException("Cant add Account ");
      }

        List<Account> accounts = accountRepository.findAll();
      account.setIsActive(false);
      account.setCustomer(customer);
      accounts.add(account);

      accountRepository.save(account);
    }


    public void updateAccount(Integer userId ,Integer customerId ,Account account){
        Customer customer =  customerRepository.findCustomerById(customerId);
        Account oldaccount = accountRepository.findAccountById(account.getId());
        User user = authRepository.findUserById(userId);

        if(customer == null){
            throw new ApiException("Customer not found ");
        }
        if(user == null){
            throw new ApiException("User not found");
        }
        if(oldaccount == null){
            throw new ApiException("Account not found");
        }
        if(customer.getUser().getId()!=userId){
            throw new ApiException("Cant add Account ");
        }
        oldaccount.setIsActive(false);
        oldaccount.setBalance(account.getBalance());
        accountRepository.save(oldaccount);
    }

    public void deleteAccount(Integer userId ,Integer accountId){
      Account account = accountRepository.findAccountById(accountId);
        User user = authRepository.findUserById(userId);

      if(account == null){
          throw new ApiException("Account not found");
      }
        if(user == null){
            throw new ApiException("User not found");
        }
        if(account.getCustomer().getUser().getId()!=userId){
            throw new ApiException("Cant add Account ");
        }
      accountRepository.delete(account);

    }

    public void activeBankAccount(Integer userId ,Integer accountId) {
        User user = authRepository.findUserById(userId);
        Account account = accountRepository.findAccountById(accountId);

        if (user == null) {
            throw new ApiException("User not found");
        }
        if (account == null) {
            throw new ApiException("Account not found");
        }
        if (!account.getCustomer().getUser().getId().equals(userId)) {
            throw new ApiException("Cant active");
        }
        account.setIsActive(true);
        accountRepository.save(account);

    }


    public void createAccount(Integer userId, Integer customerId, Account account){
        User user = authRepository.findUserById(userId);
        Customer customer = customerRepository.findCustomerById(customerId);

        if(user == null)
            throw new ApiException("User not found");

        if(customer == null)
            throw new ApiException("Customer not found");

        if(!customer.getUser().getId().equals(userId))
            throw new ApiException("Not allowed");

        account.setCustomer(customer);
        account.setIsActive(false);
        accountRepository.save(account);
    }




    public Account viewAccountDetails(Integer userId , Integer accountId){
        User user = authRepository.findUserById(userId);
        if(user == null){
            throw new ApiException("User not found");
        }
        return accountRepository.findAccountById(accountId);
    }
    public List<Account>myAccounts(Integer userId){
        User user = authRepository.findUserById(userId);
        if(user == null){
            throw new ApiException("User not found");
        }
        return accountRepository.findAllByCustomer(user.getCustomer());
    }

    public void deposit(Integer userId, Integer accountId, Double amount){
        Account account = accountRepository.findAccountById(accountId);

        if(account == null)
            throw new ApiException("Account not found");

        if(!account.getCustomer().getUser().getId().equals(userId))
            throw new ApiException("Not allowed");

        if(!account.getIsActive())
            throw new ApiException("Account not active");

        account.setBalance(account.getBalance() + amount);
        accountRepository.save(account);
    }



}
