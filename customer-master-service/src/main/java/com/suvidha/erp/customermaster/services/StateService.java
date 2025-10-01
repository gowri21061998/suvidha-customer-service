package com.suvidha.erp.customermaster.services;

import com.suvidha.erp.customermaster.dto.StateDto;

import java.util.List;

public interface StateService {
    public StateDto saveState(StateDto stateDto);
    public List<StateDto> saveListOfStates(List<StateDto> stateDtoList);
}
