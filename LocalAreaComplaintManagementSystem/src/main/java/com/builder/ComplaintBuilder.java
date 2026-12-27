package com.builder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.dto.ComplaintRequestDTO;
import com.dto.ComplaintResponseDTO;
import com.entity.Complaint;
import com.entity.Resident;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class ComplaintBuilder {
	
//	final ResidentBuilder residentBuilder;
	
	public static Complaint buildComplaintFromComplaintRequestDTO(ComplaintRequestDTO complaintRequestDTO,Resident resident) {
		return Complaint.builder()
				.title(complaintRequestDTO.getTitle())
				.description(complaintRequestDTO.getDescription())
				.priority(complaintRequestDTO.getPriority())
				.resident(resident)
				.build();
	}
	
	public static ComplaintResponseDTO buildComplaintResponseDTOFromCompaint(Complaint complaint) {
		
		return ComplaintResponseDTO.builder()
								.complaintId(complaint.getComplaintId())
								.title(complaint.getTitle())
								.description(complaint.getDescription())
								.status(complaint.getStatus())
								.priority(complaint.getPriority())
								.residentResponseDTO(ResidentBuilder.buildResidentResponseDTOFromResident(complaint.getResident()))
								.build();
	}

}
