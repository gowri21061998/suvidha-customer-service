package com.suvidha.erp.customermaster.models;

import com.suvidha.erp.customermaster.dto.CountryDto;
import com.suvidha.erp.customermaster.dto.StateDto;
import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "countries")
@Data
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String countryName;
    private String maintUser;

    @CreationTimestamp
    private LocalDate maintDate;

    @CreationTimestamp
    private LocalTime maintTime;

    private String maintTrans;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "country")
    private List<State> states;

    public CountryDto convertCountryToDto(){
        CountryDto countryDto = new CountryDto();
        countryDto.setId(this.getId());
        countryDto.setCountryName(this.getCountryName());
        countryDto.setMaintUser(this.getMaintUser());
        countryDto.setMaintTrans(this.getMaintTrans());
        if(this.getStates() != null){
            countryDto.setStates(this.getStates().stream().map(e ->
                    new StateDto(e.getId(),
                            e.getStateName(),
                            e.getCountry().getId(),
                            e.getCountry().getCountryName())).collect(Collectors.toList()));
        }
        return countryDto;
    }
}
