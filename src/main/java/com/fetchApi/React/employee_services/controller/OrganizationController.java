package com.fetchApi.React.employee_services.controller;


import com.fetchApi.React.employee_services.services.OrganizationServices;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/organization")
@RequiredArgsConstructor
public class OrganizationController {

    private final OrganizationServices organizationServices;

    @Value("${my.variable}")
    private String myVariable;

    @GetMapping(path = "/message")
    public ResponseEntity<String> getMessage(){

        String message=organizationServices.getMessage()+" variable: "+myVariable;
        return ResponseEntity.ok(message);
    }
}
