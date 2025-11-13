package com.bank.authorization.dtos.errors;

import lombok.Builder;
import lombok.Data;
import org.springframework.validation.FieldError;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class AuthError {
    private int status;
    private String error;
    private String message;
    private LocalDateTime timestamp;
    private List<FieldError> fieldErrors;
}
