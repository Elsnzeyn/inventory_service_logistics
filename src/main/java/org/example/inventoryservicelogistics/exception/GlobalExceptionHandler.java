package org.example.inventoryservicelogistics.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.example.inventoryservicelogistics.dto.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException e, HttpServletRequest request){

        var message =e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(msg -> msg.getDefaultMessage())
                .collect(Collectors.joining(", "));
        return buildResponse(HttpStatus.BAD_REQUEST.value(), message, "VALIDATION_ERROR", request.getServletPath());
    }


    @ExceptionHandler(NotFoundAvailablePlaceException.class)
    public ResponseEntity<ErrorResponse> handleNotFoundAvailablePlaceException(NotFoundAvailablePlaceException e, HttpServletRequest request){

        log.error("Error happened while finding available place {}", e.getMessage());

        return buildResponse(HttpStatus.BAD_REQUEST.value(),
                e.getMessage(),
                "AVAILABLE_PLACE_EXCEPTION",
                request.getServletPath());
    }

    @ExceptionHandler(PermissionDeniedException.class)
    public ResponseEntity<ErrorResponse> handlePermissionDeniedException(PermissionDeniedException e,
                                                                         HttpServletRequest request){

        return buildResponse(HttpStatus.UNAUTHORIZED.value(), e.getMessage(), "PERMISSION_DENIED", request.getServletPath());
    }

    private ResponseEntity<ErrorResponse> buildResponse(int status, String message, String errorCode, String path){
        return ResponseEntity.status(status).body(ErrorResponse.builder().errorCode(errorCode)
                .message(message)
                .path(path)
                .status(status)
                .timeStamp(LocalDateTime.now())
                .build());
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ErrorResponse> handleWareHouseNotFoundException(NotFoundException e, HttpServletRequest request){

        log.error("Error happened while finding wareHouse {}", e.getMessage());

        return buildResponse(HttpStatus.BAD_REQUEST.value(),
                e.getMessage(),
                "NOT_FOUND_EXCEPTION",
                request.getServletPath());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralExceptions(Exception e, HttpServletRequest request){

        log.error("Unexpected error happened in {}", e.getMessage());

        return buildResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error",
                "INTERNAL_SERVER_ERROR",
                request.getServletPath());
    }

}
