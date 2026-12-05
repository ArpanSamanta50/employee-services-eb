package com.fetchApi.React.employee_services.controller;

import com.fetchApi.React.employee_services.TestContainerConfiguration;
import com.fetchApi.React.employee_services.dto.EmployeeDto;
import com.fetchApi.React.employee_services.entity.Designation;
import com.fetchApi.React.employee_services.entity.EmployeeEntity;
import com.fetchApi.React.employee_services.repository.EmployeeRepository;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.context.annotation.Import;
import org.springframework.test.web.reactive.server.WebTestClient;

import static org.junit.jupiter.api.Assertions.*;


@Import(TestContainerConfiguration.class)
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient(timeout = "100000")
@Slf4j
class EmployeeControllerTestIT {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private WebTestClient webTestClient;

    EmployeeEntity employeeEntity;

    EmployeeDto employeeDto;
    

    @BeforeEach
    void setup(){
        employeeEntity=EmployeeEntity.builder()
                .age(25)
                .email("arpan@gmail.com")
                .designation(Designation.ASSOCIATE)
                .salary(70000.00)
                .build();
    }

    @Test
    void testGetEmployeeById_success(){
        EmployeeEntity savedEmployee=employeeRepository.save(employeeEntity);
        log.info("employee ,{}",savedEmployee.getId());
        webTestClient.get()
                .uri("/employee/getEmployee/{id}", 1L)
                .exchange()
                .expectBody().returnResult();
    }
}