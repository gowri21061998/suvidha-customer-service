package com.suvidha.erp.customermaster.controllers;

import com.suvidha.erp.customermaster.dto.CountryDto;
import com.suvidha.erp.customermaster.dto.ResponseDTO;
import com.suvidha.erp.customermaster.repo.StatesRepo;
import com.suvidha.erp.customermaster.services.CountriesService;
import com.suvidha.erp.customermaster.utilities.Utilities;
import com.suvidha.erp.customermaster.validation.ValidationGroups;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/country")
public class CountryController {
    @Autowired
    private CountriesService countriesService;

    @Autowired
    private StatesRepo statesRepo;

    Logger log = LogManager.getLogger(CountryController.class);

    @PostMapping
    public ResponseEntity<ResponseDTO> saveCountry(@Validated(ValidationGroups.Insert.class) @RequestBody CountryDto country) {
        try {
            log.trace("Inside saveCountry method " + country);

            CountryDto savedCountry = countriesService.saveContry(country);
            ResponseDTO responseDTO = new ResponseDTO(Utilities.SUCCESS_STATUS, "new country saved", savedCountry);

            log.trace("Country saved successfully");
            return ResponseEntity.status(HttpStatus.OK).body(responseDTO);
        } catch (RuntimeException e) {
            log.error("Country not saved, caused by: " + e.getMessage());

            ResponseDTO responseDTO = new ResponseDTO(Utilities.FAILED_STATUS, "country not saved", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
        }
    }

    @GetMapping("/{countryName}")
    public ResponseEntity<ResponseDTO> getCountryByName(@PathVariable String countryName) {
        try {
            CountryDto fetchedCountry = countriesService.getCountryByName(countryName);
            ResponseDTO responseDTO = new ResponseDTO(Utilities.SUCCESS_STATUS, "country found", fetchedCountry);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
        } catch (RuntimeException e) {
            ResponseDTO responseDTO = new ResponseDTO(Utilities.FAILED_STATUS, "country not found", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
        }
    }

    @GetMapping
    public ResponseEntity<ResponseDTO> getAllCountries() {
        try {
            List<CountryDto> fetchedCountry = countriesService.getAllCountries();
            ResponseDTO responseDTO = new ResponseDTO(Utilities.SUCCESS_STATUS, "country found", fetchedCountry);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
        } catch (RuntimeException e) {
            ResponseDTO responseDTO = new ResponseDTO(Utilities.FAILED_STATUS, "country not found", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
        }
    }



    @PutMapping
    public ResponseEntity<ResponseDTO> updateCountry(@Validated(ValidationGroups.Update.class) @RequestBody CountryDto country) {
        try {
            CountryDto updatedCountry = countriesService.updateCountry(country);
            ResponseDTO responseDTO = new ResponseDTO(Utilities.SUCCESS_STATUS, "country updated", updatedCountry);
            return ResponseEntity.status(HttpStatus.OK).body(responseDTO);
        } catch (RuntimeException e) {
            ResponseDTO responseDTO = new ResponseDTO(Utilities.FAILED_STATUS, "country not found", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(responseDTO);
        }
    }

    @DeleteMapping
    public ResponseEntity<ResponseDTO> deleteAllCountries() {
        countriesService.deleteAllCountries();
        ResponseDTO responseDTO = new ResponseDTO(Utilities.SUCCESS_STATUS, "all countires deleted", "all countires deleted");
        return ResponseEntity.status(HttpStatus.OK).body(responseDTO);
    }

    @DeleteMapping("/{countryId}")
    public ResponseEntity<ResponseDTO> deleteAllCountryById(@PathVariable Integer countryId) {
        countriesService.deleteCountryById(countryId);
        ResponseDTO responseDTO = new ResponseDTO(Utilities.SUCCESS_STATUS, "country deleted", "country deleted");
        return ResponseEntity.status(HttpStatus.OK).body(responseDTO);
    }

}
