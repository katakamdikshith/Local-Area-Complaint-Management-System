package com.dto;

import com.enums.ComplaintEnum;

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
public class ComplaintUpdateRequestDTO {

	
	private ComplaintEnum status;

}
