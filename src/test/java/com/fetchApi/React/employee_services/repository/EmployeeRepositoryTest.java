package com.fetchApi.React.employee_services.repository;

import com.fetchApi.React.employee_services.TestContainerConfiguration;
import com.fetchApi.React.employee_services.dto.EmployeeDto;
import com.fetchApi.React.employee_services.entity.Designation;
import com.fetchApi.React.employee_services.entity.EmployeeEntity;
import com.fetchApi.React.employee_services.services.EmployeeServices;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.context.ImportTestcontainers;
import org.springframework.context.annotation.Import;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@Import(TestContainerConfiguration.class)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
@ExtendWith(MockitoExtension.class)
class EmployeeRepositoryTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @Spy
    private ModelMapper modelMapper;

    @InjectMocks
    private EmployeeServices employeeServices;

    @Mock
    private EmployeeEntity employee;

    @BeforeEach
    void setUp()
    {
        employee=EmployeeEntity.builder()
                .id(1L)
                .name("Narayan")
                .email("narayan@gmail.com")
                .age(26)
                .salary(90000.00)
                .designation(Designation.ASSOCIATE)
                .build();
    }

    @Test
    void testFindByEmail_whenEmailIdIsValid_thenReturnEmployee()
    {
       when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));

       EmployeeDto employeeDto=employeeServices.getEmployee(1L);

       assertThat(employeeDto.getEmail()).isEqualTo("naraya@gmail.com");
    }

}