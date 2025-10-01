package com.suvidha.erp.customermaster.services;

import com.suvidha.erp.customermaster.dto.CountryDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface CountriesService {
    public CountryDto saveContry(CountryDto country);
    public CountryDto getCountry(int countryId);
    public List<CountryDto> getAllCountries();
    public void deleteCountryById(int countryId);
    public CountryDto getCountryByName(String countryName);
    public CountryDto updateCountry(CountryDto country);
    public void deleteAllCountries();
}
