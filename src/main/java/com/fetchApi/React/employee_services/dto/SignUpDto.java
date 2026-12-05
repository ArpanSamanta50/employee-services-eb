package com.fetchApi.React.employee_services.dto;


import com.fetchApi.React.employee_services.entity.Role;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Data
@Getter
@Setter
public class SignUpDto {

    private String username;

    private String email;

    private String password;

    private Set<Role> roles;
}
