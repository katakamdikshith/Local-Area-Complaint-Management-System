package com.service;

import java.util.List;

import org.springframework.stereotype.Component;

import com.dto.ComplaintRequestDTO;
import com.dto.ComplaintResponseDTO;
import com.dto.ComplaintUpdateRequestDTO;
import com.enums.ComplaintEnum;

public interface ComplaintService {
	
	public ComplaintResponseDTO submitComplaint(ComplaintRequestDTO  complaintRequestDTO);
	
	public List<ComplaintResponseDTO> viewComplaints(int residentId);
	
	public List<ComplaintResponseDTO> viewComplaintsCompleted(int residentId);
	
	public List<ComplaintResponseDTO> viewAllCompaints();
	
	public ComplaintResponseDTO updateComplaint(int complaintId ,ComplaintUpdateRequestDTO complaintUpdate);

}
