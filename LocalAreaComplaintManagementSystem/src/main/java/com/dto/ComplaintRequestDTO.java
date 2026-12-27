package com.dto;


import com.entity.Resident;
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
public class ComplaintRequestDTO {
	
	private String title;
	
	private String description;
	
	private ComplaintPriority priority;
	
	private int residentId;
	
	

}
