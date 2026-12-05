package com.fetchApi.React.employee_services.services;

import com.fetchApi.React.employee_services.dto.EmployeeDto;
import com.fetchApi.React.employee_services.entity.EmployeeEntity;
import com.fetchApi.React.employee_services.exception.EmployeeAlreadyExistException;
import com.fetchApi.React.employee_services.exception.EmployeeNotFoundException;
import com.fetchApi.React.employee_services.repository.EmployeeRepository;
import jakarta.persistence.LockModeType;
import lombok.Locked;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeServices {

    private final EmployeeRepository employeeRepository;

    private final ModelMapper modelMapper;

    public EmployeeDto createEmployee(EmployeeDto employeeDto) {
        EmployeeEntity employeeEntity=employeeRepository.findByEmail(employeeDto.getEmail())
                .orElse(null);
        log.info("employee: ,{}",employeeEntity);
        if(employeeEntity!=null)
        {
            throw new EmployeeAlreadyExistException("employee already exist with the email: "
                    +employeeDto.getEmail()
            );
        }

        EmployeeEntity newEmployee=modelMapper.map(employeeDto, EmployeeEntity.class);

        EmployeeEntity savedEmployee=employeeRepository.save(newEmployee);
        log.info("employee: ,{}",savedEmployee);
        return modelMapper.map(savedEmployee,EmployeeDto.class);
    }


    public EmployeeDto getEmployee(Long id)
    {
        EmployeeEntity employee=employeeRepository.findById(id)
                .orElseThrow(()->new EmployeeNotFoundException("employee not found by id: "+id));

        return modelMapper.map(employee, EmployeeDto.class);
    }

    public EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto)
    {
        EmployeeEntity existingEmployee=employeeRepository.findById(id)
                .orElseThrow(()->new EmployeeNotFoundException("employee not found bu id: "+id+", can not proceed to update"));

        EmployeeEntity newEmployee=modelMapper.map(employeeDto, EmployeeEntity.class);
        modelMapper.map(newEmployee, existingEmployee);
        existingEmployee.setId(id);

        EmployeeEntity savedEmployee=employeeRepository.save(existingEmployee);

        return modelMapper.map(savedEmployee, EmployeeDto.class);
    }

    public boolean deleteEmployee(Long id)
    {
        EmployeeEntity employeeEntity=
                employeeRepository.findById(id).orElseThrow(
                        ()->new EmployeeNotFoundException("employee not found by id: "+id+", cannot delete")
                );
        employeeRepository.deleteById(id);
        return true;
    }

    public List<EmployeeDto> getAllEmployees() {

        List<EmployeeEntity> employees=employeeRepository.findAll();

        List<EmployeeDto> employeeDtoList=employees.stream().map(employee-> modelMapper.map(employee, EmployeeDto.class))
                .toList();

        return employeeDtoList;
    }


}
