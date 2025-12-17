package com.example.bankmangmentsystem.Service;

import com.example.bankmangmentsystem.Api.ApiException;
import com.example.bankmangmentsystem.DtoIn.EmployeeRegisterDtoIn;
import com.example.bankmangmentsystem.Model.Employee;
import com.example.bankmangmentsystem.Model.User;
import com.example.bankmangmentsystem.Repository.AuthRepository;
import com.example.bankmangmentsystem.Repository.EmployeeRepository;
import com.example.bankmangmentsystem.Repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    private final UserRepository userRepository;
    private final AuthRepository authRepository;


    public List<Employee>getAllEmployees(){
        return employeeRepository.findAll();
    }

    public void addEmployee(Integer userId ,EmployeeRegisterDtoIn employeeRegisterDtoIn) {
        User user = authRepository.findUserById(userId);

        if(user == null){
            throw new ApiException("User not found");
        }
        Employee employee = new Employee();
        employee.setSalary(employeeRegisterDtoIn.getSalary());
        employee.setPosition(employeeRegisterDtoIn.getPosition());
        user.setUsername(employeeRegisterDtoIn.getUsername());
        user.setRole(employeeRegisterDtoIn.getRole());
        user.setPassword(employeeRegisterDtoIn.getPassword());
        user.setEmail(employeeRegisterDtoIn.getEmail());

        employee.setUser(user);
        user.setEmployee(employee);

        employeeRepository.save(employee);

    }

    public void updateEmployee(Integer userId ,Integer employeeId,EmployeeRegisterDtoIn employeeRegisterDtoIn){
        Employee old   =employeeRepository.findEmployeeById(employeeRegisterDtoIn.getId());

        if(old == null){
            throw new ApiException("Employee not found ");
        }
        old.setPosition(employeeRegisterDtoIn.getPosition());
        old.setSalary(employeeRegisterDtoIn.getSalary());

         User user = old.getUser();
        user.setUsername(employeeRegisterDtoIn.getUsername());
        user.setRole(employeeRegisterDtoIn.getRole());
        user.setPassword(employeeRegisterDtoIn.getPassword());
        user.setEmail(employeeRegisterDtoIn.getEmail());

        old.setUser(user);

        employeeRepository.save(old);
    }

    public void deleteEmployee(Integer userId ,Integer employeeId){
        Employee emp = employeeRepository.findEmployeeById(employeeId);

        if(emp == null){
            throw new ApiException("Employee not found");
        }

        employeeRepository.delete(emp);

    }
}
