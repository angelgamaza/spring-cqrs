package com.gamaza.examples.cqrs.common.exception;

import com.gamaza.examples.cqrs.common.dto.ProblemDetailDto;
import com.gamaza.examples.cqrs.common.util.ExceptionUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;
import java.util.stream.Collectors;

import static org.springframework.http.HttpStatus.*;

@RestControllerAdvice
public class GlobalExceptionHandler {

    // Global constants
    private static final String DESCRIPTION = "description";
    private static final String VALIDATION_ERRORS = "validation_errors";

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    ResponseEntity<ProblemDetailDto> handleValidationException(MethodArgumentNotValidException exception) {
        ProblemDetailDto result = ProblemDetailDto.ProblemDetailDtoBuilder
                .newInstance(BAD_REQUEST, "Validation failed for the submitted payload")
                .withTitle("Bad Request")
                .withProperty(DESCRIPTION, "One or more fields did not comply with validation constraints")
                .withProperty(VALIDATION_ERRORS, this.extractValidationErrors(exception))
                .build();

        return new ResponseEntity<>(result, BAD_REQUEST);
    }

    @ExceptionHandler(value = NotFoundException.class)
    ResponseEntity<ProblemDetailDto> handleNotFoundException(Exception exception) {
        ProblemDetailDto result = ProblemDetailDto.ProblemDetailDtoBuilder
                .newInstance(NOT_FOUND, ExceptionUtils.getCauseOrDefaultMessage(exception))
                .withTitle("Resource not found")
                .withProperty(DESCRIPTION, "The resource can not be found on the server")
                .build();

        return new ResponseEntity<>(result, NOT_FOUND);
    }

    @ExceptionHandler(value = AlreadyExistsException.class)
    ResponseEntity<ProblemDetailDto> handleAlreadyExistsException(Exception exception) {
        ProblemDetailDto result = ProblemDetailDto.ProblemDetailDtoBuilder
                .newInstance(CONFLICT, ExceptionUtils.getCauseOrDefaultMessage(exception))
                .withTitle("Resource already exists")
                .withProperty(DESCRIPTION, "The resource already exists on the server and cannot be duplicated")
                .build();

        return new ResponseEntity<>(result, CONFLICT);
    }

    @ExceptionHandler(value = Exception.class)
    ResponseEntity<ProblemDetailDto> handleException(Exception exception) {
        return ResponseEntity.internalServerError().body(
                ProblemDetailDto.ProblemDetailDtoBuilder
                        .newInstance(INTERNAL_SERVER_ERROR, ExceptionUtils.getCauseOrDefaultMessage(exception))
                        .withTitle("Internal server error")
                        .withProperty(DESCRIPTION, "Server response with an Internal Error")
                        .build()
        );
    }

    /**
     * Extracts validation errors from the MethodArgumentNotValidException and returns a map of field names to error messages
     *
     * @param e The {@link MethodArgumentNotValidException} containing the validation errors
     * @return The {@link Map} built
     */
    private Map<String, String> extractValidationErrors(MethodArgumentNotValidException e) {
        return e.getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(
                        Collectors.toMap(
                                FieldError::getField,
                                error -> error.getDefaultMessage() != null ? error.getDefaultMessage() : "Invalid value",
                                (existing, replacement) -> String.format("%s, %s", existing, replacement)
                        )
                );
    }

}
