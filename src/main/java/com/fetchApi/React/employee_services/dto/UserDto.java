package com.fetchApi.React.employee_services.dto;

import com.fetchApi.React.employee_services.entity.Role;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
public class UserDto {

    private Long id;
    private String username;

    private String email;

    private String accessToken;

    private String refreshToken;

    private List<Role> roles;
}
