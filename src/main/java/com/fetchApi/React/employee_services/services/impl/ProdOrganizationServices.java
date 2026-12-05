package com.fetchApi.React.employee_services.services.impl;

import com.fetchApi.React.employee_services.services.OrganizationServices;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile(value = "prod")
public class ProdOrganizationServices implements OrganizationServices {

    public String getMessage(){
        return "Prod Organization";
    }
}
