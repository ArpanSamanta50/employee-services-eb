package com.fetchApi.React.employee_services.dto;

import com.fetchApi.React.employee_services.entity.Designation;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class EmployeeDto {

    private Long id;

    private String name;

    private String email;

    private Double salary;

    private Integer age;

    private Designation designation;
}
