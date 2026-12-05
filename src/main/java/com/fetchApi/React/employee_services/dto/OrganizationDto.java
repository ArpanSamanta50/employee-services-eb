package com.fetchApi.React.employee_services.dto;


import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
public class OrganizationDto {

    private Long orgId;

    private String orgName;

    private String details;

    private Double netWorth;
}
