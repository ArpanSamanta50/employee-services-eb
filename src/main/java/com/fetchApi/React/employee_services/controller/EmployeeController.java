package com.fetchApi.React.employee_services.controller;


import com.fetchApi.React.employee_services.dto.EmployeeDto;
import com.fetchApi.React.employee_services.entity.EmployeeEntity;
import com.fetchApi.React.employee_services.services.EmployeeServices;
import com.sun.net.httpserver.HttpsServer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/employee")
@Slf4j
public class EmployeeController {

    private final EmployeeServices employeeServices;

    @PostMapping("/createEmployee")
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody EmployeeDto employeeDto)
    {
        log.info("entered in employee service: {}",employeeDto);
        EmployeeDto newEmployeeDto=employeeServices.createEmployee(employeeDto);
        log.info("new employee created: {}",newEmployeeDto);
        return new ResponseEntity<>(newEmployeeDto, HttpStatus.CREATED);
    }

    @GetMapping("/getEmployee/{id}")
    public ResponseEntity<EmployeeDto> getEmployee(@PathVariable Long id)
    {
        EmployeeDto employeeDto=employeeServices.getEmployee(id);
        
        return new ResponseEntity<>(employeeDto, HttpStatus.OK);
    }

    @PutMapping("/updateEmployee")
    @Secured("ROLE_ADMIN")
    public ResponseEntity<EmployeeDto> updateEmployee(@RequestBody EmployeeDto employeeDto,@RequestParam Long id)
    {
        EmployeeDto updatedEmployee=employeeServices
                .updateEmployee(id, employeeDto);

        return new ResponseEntity<>(updatedEmployee, HttpStatus.OK);
    }

    @DeleteMapping("/deleteEmployee")
    @Secured("ROLE_ADMIN")
    public ResponseEntity<String> deleteEmployee(@RequestParam Long id)
    {
        if(employeeServices.deleteEmployee(id))
        {
            return new ResponseEntity<>("employee deleted", HttpStatus.ACCEPTED);
        }
        else{
            return new ResponseEntity<>("employee not deleted",HttpStatus.NO_CONTENT);
        }
    }

    @GetMapping("/getAllEmployees")
    public ResponseEntity<List<EmployeeDto>> getAllEmployees()
    {
        List<EmployeeDto> employeeDtos=employeeServices
                .getAllEmployees();

        return ResponseEntity.ok(employeeDtos);
    }

}
