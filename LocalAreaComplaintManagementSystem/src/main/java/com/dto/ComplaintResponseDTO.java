package com.dto;

import com.entity.Resident;
import com.enums.ComplaintEnum;
import com.enums.ComplaintPriority;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ComplaintResponseDTO {
	
	private int complaintId;
	
	private String title;
	
	private String description;
	
	private ComplaintEnum status;
	
	private ComplaintPriority priority;
	
	private ResidentResponseDTO residentResponseDTO;
	
	
	

}
