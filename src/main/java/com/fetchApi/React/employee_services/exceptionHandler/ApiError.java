package com.fetchApi.React.employee_services.exceptionHandler;

import lombok.Builder;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@Data
@Builder
public class ApiError {
    private String message;

    private HttpStatus httpStatus;

    @CreationTimestamp
    private LocalDateTime issueOccuredAt;
}
