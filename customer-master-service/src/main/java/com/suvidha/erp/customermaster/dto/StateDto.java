package com.suvidha.erp.customermaster.dto;

import com.suvidha.erp.customermaster.models.State;
import com.suvidha.erp.customermaster.validation.ValidationGroups;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StateDto {
    @NotNull(groups = ValidationGroups.Update.class, message = "id required")
    private Integer id;
    @NotNull(groups = {ValidationGroups.Insert.class, ValidationGroups.Update.class}, message = "state name required")
    private String stateName;
    private Integer countryId;
    @NotNull(groups = {ValidationGroups.Insert.class}, message = "country name required")
    private String countryName;

    public State convertDtoToState() {
        State state = new State();
        state.setId(this.getId());
        state.setStateName(this.getStateName());
        return state;
    }

}
