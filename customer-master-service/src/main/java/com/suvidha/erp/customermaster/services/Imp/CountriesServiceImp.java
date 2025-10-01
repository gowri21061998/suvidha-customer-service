package com.suvidha.erp.customermaster.services.Imp;

import com.suvidha.erp.customermaster.dto.CountryDto;
import com.suvidha.erp.customermaster.models.Country;
import com.suvidha.erp.customermaster.repo.CountriesRepo;
import com.suvidha.erp.customermaster.services.CountriesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CountriesServiceImp implements CountriesService {

    @Autowired
    private CountriesRepo countriesRepo;

    @Override
    public CountryDto saveContry(CountryDto countryDto) {
        if(validateCountry(countryDto.getCountryName())) throw new RuntimeException("Country already exists");

        Country countryToSave = countryDto.convertDtoToCountries();

        Country savedCountry = countriesRepo.save(countryToSave);
        System.out.println("Country has been saved successfully");
        CountryDto contryDto = savedCountry.convertCountryToDto();
        System.out.println("Saved countries " + savedCountry);
        return contryDto;
    }

    @Override
    public CountryDto getCountry(int countryId) {
        Country country = countriesRepo.findById(countryId).get();
        return country.convertCountryToDto();
    }

    @Override
    public List<CountryDto> getAllCountries() {
        List<Country> countryList = countriesRepo.findAll();
        return countryList.stream().map(e-> new CountryDto()).collect(Collectors.toList());
    }

    @Override
    public void deleteCountryById(int countryId) {
        countriesRepo.deleteById(countryId);
    }

    private boolean validateCountry(String countryName) {
        return countriesRepo.existsCountryByCountryName(countryName);
    }

    @Override
    public CountryDto getCountryByName(String countryName) {
        if(!validateCountry(countryName)) throw new RuntimeException("Country does not exists");
        Country country = countriesRepo.findCountryByCountryName(countryName).get();
        return country.convertCountryToDto();
    }

    @Override
    public CountryDto updateCountry(CountryDto country) {
        if(!validateCountryById(country.getId())) throw new RuntimeException("Country does not exists, not able to update");
        Country updatedCountry = countriesRepo.save(country.convertDtoToCountries());
        return updatedCountry.convertCountryToDto();
    }

    private boolean validateCountryById(Integer countryId) {
        return countriesRepo.existsById(countryId);
    }

    @Override
    public void deleteAllCountries() {
        countriesRepo.deleteAll();
    }
}
