package com.suvidha.erp.customermaster.controllers;

import com.suvidha.erp.customermaster.dto.ResponseDTO;
import com.suvidha.erp.customermaster.dto.StateDto;
import com.suvidha.erp.customermaster.models.State;
import com.suvidha.erp.customermaster.repo.StatesRepo;
import com.suvidha.erp.customermaster.utilities.Utilities;
import com.suvidha.erp.customermaster.validation.ValidationGroups;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/states")
public class StatesController {

    private final StatesRepo statesRepo;

    public StatesController(StatesRepo statesRepo) {
        this.statesRepo = statesRepo;
    }

    @GetMapping
    public ResponseEntity<ResponseDTO> getAllStates() {
        try {
            List<State> fetchedStates = statesRepo.findAll();

            ResponseDTO responseDTO = new ResponseDTO(Utilities.SUCCESS_STATUS, "country found", fetchedStates);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
        } catch (RuntimeException e) {
            ResponseDTO responseDTO = new ResponseDTO(Utilities.FAILED_STATUS, "country not found", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
        }
    }

    @PostMapping
    public ResponseEntity<ResponseDTO> saveState(@RequestBody @Validated(ValidationGroups.Insert.class) StateDto stateDto) {

    }
}
