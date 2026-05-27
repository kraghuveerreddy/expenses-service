package com.learning.expensesservice.dto.response;

import org.springframework.http.HttpStatus;

import java.io.Serializable;
import java.time.LocalDateTime;

public record ErrorResponse(LocalDateTime timestamp, String message, HttpStatus status, String path) implements Serializable {
}
