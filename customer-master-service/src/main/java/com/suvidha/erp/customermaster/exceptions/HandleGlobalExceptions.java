package com.suvidha.erp.customermaster.exceptions;

import com.suvidha.erp.customermaster.dto.CountryDto;
import com.suvidha.erp.customermaster.dto.ResponseDTO;
import com.suvidha.erp.customermaster.utilities.Utilities;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class HandleGlobalExceptions {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ResponseDTO> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage()));

        ResponseDTO responseDTO = new ResponseDTO(Utilities.FAILED_STATUS, "invalid request", errors);
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
    }
}
