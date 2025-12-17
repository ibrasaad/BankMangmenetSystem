package com.example.bankmangmentsystem.Service;

import com.example.bankmangmentsystem.Api.ApiException;
import com.example.bankmangmentsystem.Model.User;
import com.example.bankmangmentsystem.Repository.AuthRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MyUserDetailsService implements UserDetailsService {

private final AuthRepository authRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user=authRepository.findUserByUsername(username);

        if(user == null){
            throw new ApiException("User not found");
        }

        return user;
    }
}
