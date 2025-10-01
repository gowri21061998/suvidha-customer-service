package com.suvidha.erp.customermaster.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.suvidha.erp.customermaster.models.Country;
import com.suvidha.erp.customermaster.models.State;
import com.suvidha.erp.customermaster.validation.ValidationGroups;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CountryDto {

    @NotNull(groups = ValidationGroups.Update.class, message = "id required")
    private Integer id;

    @NotNull(groups = {ValidationGroups.Update.class, ValidationGroups.Insert.class}, message = "country name requiried")
    @NotBlank(groups = {ValidationGroups.Update.class, ValidationGroups.Insert.class}, message = "country name can't blank")
    private String countryName;
    private List<StateDto> states;
    @NotNull(groups = {ValidationGroups.Update.class, ValidationGroups.Insert.class}, message = "maint user required")
    @NotBlank(groups = {ValidationGroups.Update.class, ValidationGroups.Insert.class}, message = "maint user should not blank")
    private String maintUser;
    @NotNull(groups = {ValidationGroups.Update.class, ValidationGroups.Insert.class}, message = "maint trans required")
    @NotBlank(groups = {ValidationGroups.Update.class, ValidationGroups.Insert.class}, message = "maint trans should not blank")
    private String maintTrans;


    public Country convertDtoToCountries() {
        Country country = new Country();
        country.setId(this.getId());
        country.setCountryName(this.getCountryName());
        country.setMaintUser(this.getMaintUser());
        country.setMaintTrans(this.getMaintTrans());
        return country;
    }
}
