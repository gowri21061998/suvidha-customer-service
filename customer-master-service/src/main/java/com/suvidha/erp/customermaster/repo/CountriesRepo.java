package com.suvidha.erp.customermaster.repo;

import com.suvidha.erp.customermaster.models.Country;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CountriesRepo extends JpaRepository<Country, Integer> {
    public Optional<Country> findCountryByCountryName(String countryName);
    public boolean existsCountryByCountryName(String countryName);
}
