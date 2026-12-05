package com.fetchApi.React.employee_services.controller;


import com.fetchApi.React.employee_services.dto.LoginDto;
import com.fetchApi.React.employee_services.dto.SignUpDto;
import com.fetchApi.React.employee_services.dto.UserDto;
import com.fetchApi.React.employee_services.services.AuthServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/auth")
public class AuthController {

    private final AuthServices authServices;

    @PostMapping("/signup")
    public ResponseEntity<UserDto> signup(@RequestBody SignUpDto signUpDto) {
        UserDto userDto = authServices.signup(signUpDto);
        return new ResponseEntity<>(userDto, HttpStatus.ACCEPTED);
    }

    @PostMapping("/login")
    public ResponseEntity<UserDto> login(@RequestBody LoginDto loginDto){
        UserDto userDto=authServices.login(loginDto);
        return new ResponseEntity<>(userDto, HttpStatus.ACCEPTED);
    }
}
