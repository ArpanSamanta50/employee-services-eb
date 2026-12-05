package com.fetchApi.React.employee_services.exception;

public class EmployeeAlreadyExistException extends RuntimeException{

    public EmployeeAlreadyExistException(String message)
    {
        super(message);
    }
}
