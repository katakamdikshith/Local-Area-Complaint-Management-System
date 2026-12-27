package com.dto;

import com.entity.Complaint;
import com.entity.Resident;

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
public class ResidentRequestDTO {
	
	private String name;
	
	private String area;
	
	private int streetNumber;
	
	private String houseNumber;
	
	private Long phoneNumber;
	
	private String password;

}
