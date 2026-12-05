package com.fetchApi.React.employee_services.exceptionHandler;


import com.fetchApi.React.employee_services.exception.*;
import io.jsonwebtoken.JwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(EmployeeNotFoundException.class)
    public ResponseEntity<ApiError> handleEmployeeNotFoundException(EmployeeNotFoundException employeeNotFoundException)
    {
        ApiError apiError=ApiError.builder()
                .message(employeeNotFoundException.getMessage())
                .httpStatus(HttpStatus.NOT_FOUND)
                .issueOccuredAt(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(EmployeeAlreadyExistException.class)
    public ResponseEntity<ApiError> handleEmployeeAlreadyExist(EmployeeAlreadyExistException employeeAlreadyExistException)
    {
        ApiError apiError=ApiError.builder()
                .message(employeeAlreadyExistException.getMessage())
                .httpStatus(HttpStatus.CONFLICT)
                .issueOccuredAt(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(apiError, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ApiError> handleUserNotFoundException(UserNotFoundException userNotFoundException)
    {
        ApiError apiError=ApiError.builder()
                .message(userNotFoundException.getMessage())
                .httpStatus(HttpStatus.NOT_FOUND)
                .issueOccuredAt(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(apiError, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    public ResponseEntity<ApiError> handleUserAlreadyExists(UserAlreadyExistsException userAlreadyExistsException)
    {
        ApiError apiError=ApiError.builder()
                .message(userAlreadyExistsException.getMessage())
                .httpStatus(HttpStatus.CONFLICT)
                .issueOccuredAt(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(apiError, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(UnAuthorizedException.class)
    public ResponseEntity<ApiError> handleUnauthorizedException(UnAuthorizedException unAuthorizedException){
        ApiError apiError=ApiError.builder()
                .message(unAuthorizedException.getMessage())
                .httpStatus(HttpStatus.UNAUTHORIZED)
                .issueOccuredAt(LocalDateTime.now())
                .build();

        return new ResponseEntity<>(apiError, HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiError> unAuthenticationException(AuthenticationException ex)
    {
        ApiError apiError=ApiError.builder()
                .message(ex.getMessage())
                .issueOccuredAt(LocalDateTime.now())
                .httpStatus(HttpStatus.UNAUTHORIZED)
                .build();

        return new ResponseEntity<>(apiError,HttpStatus.UNAUTHORIZED);
    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiError> handleAuthenticationException(AccessDeniedException accessDeniedException)
    {
        ApiError apiError=ApiError
                .builder()
                .message(accessDeniedException.getMessage())
                .issueOccuredAt(LocalDateTime.now())
                .httpStatus(HttpStatus.FORBIDDEN)
                .build();

        return new ResponseEntity<>(apiError,HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(JwtException.class)
    public ResponseEntity<ApiError> handleJwtException(JwtException ex) {
        ApiError apiError = ApiError.builder()
                .message(ex.getMessage())
                .issueOccuredAt(LocalDateTime.now())
                .httpStatus(HttpStatus.UNAUTHORIZED)
                .build();
        return new ResponseEntity<>(apiError, HttpStatus.UNAUTHORIZED);
    }

}
