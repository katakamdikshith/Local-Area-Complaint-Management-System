package com.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.builder.ResidentBuilder;
import com.dao.ResidentRepository;
import com.dto.ComplaintRequestDTO;
import com.dto.ComplaintResponseDTO;
import com.dto.ResidentRequestDTO;
import com.dto.ResidentResponseDTO;
import com.entity.Resident;
import com.service.ResidentService;

@Service
public class ResidentServiceImpl implements ResidentService{
	
	@Autowired
	ResidentBuilder residentBuilder;
	
	@Autowired
	ResidentRepository residentRepository;
	

	@Override
	public ResidentResponseDTO addResident(ResidentRequestDTO residentRequestDTO) {
		
		Resident resident = residentBuilder.buildResdientFromResidentRequestDTO(residentRequestDTO);
		
		Resident save = residentRepository.save(resident);
		
				return residentBuilder.buildResidentResponseDTOFromResident(save) ;
	}

	

}
