package com.example.bankmangmentsystem.Service;

import com.example.bankmangmentsystem.Api.ApiException;
import com.example.bankmangmentsystem.DtoIn.CustomerRegisterDtoIn;
import com.example.bankmangmentsystem.Model.Account;
import com.example.bankmangmentsystem.Model.Customer;
import com.example.bankmangmentsystem.Model.User;
import com.example.bankmangmentsystem.Repository.AuthRepository;
import com.example.bankmangmentsystem.Repository.CustomerRepository;
import com.example.bankmangmentsystem.Repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final UserRepository userRepository;
    private final AuthRepository authRepository;

    public List<Customer> getAllCustomers(){
       return  customerRepository.findAll();
    }

    public void addCustomer(Integer userId ,CustomerRegisterDtoIn customerRegisterDtoIn){
        User user = authRepository.findUserById(userId);

        if(user == null){
            throw new ApiException("User not found");
        }
        if(customerRegisterDtoIn.getId()!=userId){
            throw new ApiException("Cant add it");
        }
        Customer customer = new Customer();
        customer.setPhoneNumber(customerRegisterDtoIn.getPhoneNumber());

        user.setUsername(customerRegisterDtoIn.getUsername());
        user.setPassword(customerRegisterDtoIn.getPassword());
        user.setEmail(customerRegisterDtoIn.getEmail());

        customer.setUser(user);

        user.setCustomer(customer);

        customerRepository.save(customer);
        userRepository.save(user);


    }

    public void updateCustomer(Integer userId ,Integer customerId ,CustomerRegisterDtoIn customerRegisterDtoIn){
        Customer customer  =customerRepository.findCustomerById(customerId);

        User user = authRepository.findUserById(userId);

        if(user == null){
            throw new ApiException("User not found");
        }
        if(customer == null){
            throw new ApiException("Customer not found");
        }

        customer.setPhoneNumber(customerRegisterDtoIn.getPhoneNumber());
        user.setUsername(customerRegisterDtoIn.getUsername());
        user.setPassword(customerRegisterDtoIn.getPassword());
        user.setEmail(customerRegisterDtoIn.getEmail());



        customer.setUser(user);

        customerRepository.save(customer);


    }

    public void deleteCustomer(Integer userId ,Integer customerId){
        Customer customer  =customerRepository.findCustomerById(customerId);
        User user = authRepository.findUserById(userId);

        if(user == null){
            throw new ApiException("User not found");
        }

        if(customer == null){
            throw new ApiException("Customer not found");
        }
        customerRepository.delete(customer);

    }
}
