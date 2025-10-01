package com.suvidha.erp.customermaster.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ResponseDTO {
    String status;
    String message;
    Object body;
}
