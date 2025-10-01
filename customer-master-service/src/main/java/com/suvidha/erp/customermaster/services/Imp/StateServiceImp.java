package com.suvidha.erp.customermaster.services.Imp;

import com.suvidha.erp.customermaster.dto.StateDto;
import com.suvidha.erp.customermaster.exceptions.ResourceNotFoundException;
import com.suvidha.erp.customermaster.models.Country;
import com.suvidha.erp.customermaster.models.State;
import com.suvidha.erp.customermaster.repo.CountriesRepo;
import com.suvidha.erp.customermaster.repo.StatesRepo;
import com.suvidha.erp.customermaster.services.StateService;
import org.springframework.beans.factory.annotation.Autowired;
import   com.suvidha.erp.customermaster.models.
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StateServiceImp implements StateService {

    @Autowired
    private StatesRepo statesRepo;

    @Autowired
    private CountriesRepo countriesRepo;

    @Override
    public StateDto saveState(StateDto stateDto) {
     Country country = countriesRepo.findCountryByCountryName(stateDto.getCountryName()).orElseThrow(() -> new ResourceNotFoundException("Country not found"));
     State state = stateDto.convertDtoToState();
     state.setCountry(country);

     State savedState = statesRepo.save(state);
     System.out.println("State has been saved successfully");
     return savedState.convertStateToDto();
    }

    @Override
    public List<StateDto> saveListOfStates(List<StateDto> stateDtoList) {

        return List.of();
    }
}
