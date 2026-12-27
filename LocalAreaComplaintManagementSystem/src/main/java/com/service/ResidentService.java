package com.service;

import org.springframework.stereotype.Component;

import com.dto.ComplaintRequestDTO;
import com.dto.ComplaintResponseDTO;
import com.dto.ResidentRequestDTO;
import com.dto.ResidentResponseDTO;

@Component
public interface ResidentService {
	
	public ResidentResponseDTO addResident(ResidentRequestDTO residentRequestDTO);
	
//	public ComplaintResponseDTO submitComplaint(ComplaintRequestDTO complaintRequestDTO);

}
