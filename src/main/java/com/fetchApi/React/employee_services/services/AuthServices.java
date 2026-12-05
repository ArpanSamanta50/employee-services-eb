package com.fetchApi.React.employee_services.services;

import com.fetchApi.React.employee_services.dto.LoginDto;
import com.fetchApi.React.employee_services.dto.SignUpDto;
import com.fetchApi.React.employee_services.dto.UserDto;
import com.fetchApi.React.employee_services.entity.EmployeeEntity;
import com.fetchApi.React.employee_services.entity.Role;
import com.fetchApi.React.employee_services.entity.UserEntity;
import com.fetchApi.React.employee_services.exception.UnAuthorizedException;
import com.fetchApi.React.employee_services.exception.UserAlreadyExistsException;
import com.fetchApi.React.employee_services.exception.UserNotFoundException;
import com.fetchApi.React.employee_services.repository.UserRepository;
import com.fetchApi.React.employee_services.services.auth.JwtServices;
import io.micrometer.observation.annotation.Observed;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;


import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServices {

    private final UserRepository userRepository;

    private final ModelMapper modelMapper;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtServices jwtServices;

    @Observed(name = "auth.signup")
    public UserDto signup(SignUpDto signUpDto){
        UserEntity userEntity=userRepository.findByEmail(signUpDto.getEmail()).orElse(null);
        if(userEntity!=null){
            throw new UserAlreadyExistsException("user already exist, please login");
        }
        UserEntity user=modelMapper.map(signUpDto,UserEntity.class);
        user.setPassword(passwordEncoder.encode(signUpDto.getPassword()));

        UserEntity savedUser=userRepository.save(user);

        return modelMapper.map(savedUser,UserDto.class);
    }

    @Observed(name = "auth.login")
    public UserDto login(LoginDto loginDto){
        UserEntity userEntity=userRepository.findByEmail(loginDto.getEmail())
                .orElseThrow(()->new UserNotFoundException("user not found by email: "+loginDto.getEmail()));

        log.info("user is,{}",userEntity.getUsername());
        if(loginDto.getRole()==null){
            log.warn("role is null");
            throw new UnAuthorizedException("role is null");
        }
        if(Arrays.stream(Role.values()).noneMatch(r->loginDto.getRole().name().equals(r.name()))){
            log.error("role does not exist");
            throw new UnAuthorizedException("role does not exist");
        }
        if(userEntity.getRoles().stream().noneMatch(r->loginDto.getRole().name().equals(r.name()))){
            throw new UnAuthorizedException("roles are not matching");
        }
        Authentication authentication=null;
        try {
            authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())
            );
        }catch (Exception e)
        {
            throw new UnAuthorizedException(e.getMessage());
        }
        log.info("authentication is,{}",authentication.isAuthenticated());

        if(authentication.isAuthenticated()){
            SecurityContextHolder.getContext().setAuthentication(authentication);
            String token=jwtServices.generateAccessToken(userEntity, List.of(loginDto.getRole()));
            UserDto userDto=modelMapper.map(userEntity,UserDto.class);
            userDto.setAccessToken(token);
            return userDto;
        }
        return null;
    }


}
