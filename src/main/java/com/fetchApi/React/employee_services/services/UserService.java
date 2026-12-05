package com.fetchApi.React.employee_services.services;

import com.fetchApi.React.employee_services.entity.UserEntity;
import com.fetchApi.React.employee_services.exception.UserNotFoundException;
import com.fetchApi.React.employee_services.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username){
        return userRepository.findByEmail(username).orElseThrow(()->
                new UserNotFoundException("user not found by email: "+username));
    }
}
