package com.fetchApi.React.employee_services.dto;

import com.fetchApi.React.employee_services.entity.Role;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class LoginDto {

    private String email;

    private String password;

    private Role role;
}
