package com.suvidha.erp.customermaster.models;

import com.suvidha.erp.customermaster.dto.StateDto;
import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name ="states")
@Data
public class State {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String stateName;
    private String maintUser;
    private String maintTrans;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "country_id")
    private Country country;

    public StateDto convertStateToDto() {
        StateDto stateDto = new StateDto();
        stateDto.setId(this.id);
        stateDto.setStateName(this.stateName);
        stateDto.setCountryId(this.country.getId());
        stateDto.setCountryName(this.country.getCountryName());
        return stateDto;
    }
}
