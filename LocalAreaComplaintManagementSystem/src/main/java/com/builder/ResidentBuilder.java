package com.builder;

import org.springframework.stereotype.Component;

import com.dto.ResidentRequestDTO;
import com.dto.ResidentResponseDTO;
import com.entity.Resident;

@Component
public class ResidentBuilder {
	
	
	public static Resident buildResdientFromResidentRequestDTO(ResidentRequestDTO residentRequestDTO) {
		
		return Resident.builder()
				.name(residentRequestDTO.getName())
				.area(residentRequestDTO.getArea())
				.streetNumber(residentRequestDTO.getStreetNumber())
				.houseNumber(residentRequestDTO.getHouseNumber())
				.phoneNumber(residentRequestDTO.getPhoneNumber())
				.password(residentRequestDTO.getPassword())
				.build();
	}
	
	public static ResidentResponseDTO buildResidentResponseDTOFromResident(Resident resident) {
		
		return ResidentResponseDTO.builder()
								.residentId(resident.getResidentId())
								.name(resident.getName())
								.area(resident.getArea())
								.streetNumber(resident.getStreetNumber())
								.houseNumber(resident.getHouseNumber())
								.phoneNumber(resident.getPhoneNumber())
								.password(resident.getPassword())
								.build();	
	}

}
