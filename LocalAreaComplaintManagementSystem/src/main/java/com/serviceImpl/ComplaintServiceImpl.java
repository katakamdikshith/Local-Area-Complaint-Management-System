package com.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.builder.ComplaintBuilder;
import com.dao.ComplaintRepository;
import com.dao.ResidentRepository;
import com.dto.ComplaintRequestDTO;
import com.dto.ComplaintResponseDTO;
import com.dto.ComplaintUpdateRequestDTO;
import com.entity.Complaint;
import com.entity.Resident;
import com.enums.ComplaintEnum;
import com.exceptions.NoDataFoundException;
import com.service.ComplaintService;

@Service
public class ComplaintServiceImpl implements ComplaintService{
	
	@Autowired
	ComplaintRepository complaintRepository;
	
	@Autowired
	ComplaintBuilder complaintBuilder;
	
	@Autowired
	ResidentRepository residentRepository;

	@Override
	public ComplaintResponseDTO submitComplaint(ComplaintRequestDTO complaintRequestDTO) {

	    Resident resident = residentRepository.findById(
	            complaintRequestDTO.getResidentId()
	    ).orElseThrow(() -> new RuntimeException("Resident not found"));

	    Complaint complaint = complaintBuilder
	            .buildComplaintFromComplaintRequestDTO(complaintRequestDTO, resident);

	    Complaint save = complaintRepository.save(complaint);

	    return complaintBuilder.buildComplaintResponseDTOFromCompaint(save);
	}

	@Override
	public List<ComplaintResponseDTO> viewComplaints(int residentId) {
		
		List<Complaint> findbyResident_ResidentIdAndStatus = complaintRepository.findByResident_ResidentIdAndStatusNot(residentId, ComplaintEnum.COMPLETED);
		
		List<ComplaintResponseDTO> response=new ArrayList<ComplaintResponseDTO>();
		
		System.out.println(findbyResident_ResidentIdAndStatus+"this is before condition code");
		
		if(findbyResident_ResidentIdAndStatus.isEmpty()) {
			
			throw new NoDataFoundException("No Complaint there with that Resident id"+residentId);
		}else {
		
				for(Complaint list:findbyResident_ResidentIdAndStatus) {
					
					ComplaintResponseDTO complaintResponseDTOFromCompaint = complaintBuilder.buildComplaintResponseDTOFromCompaint(list);
					
					response.add(complaintResponseDTOFromCompaint);
				}
				
				return response;
				
		}	
	}

	@Override
	public List<ComplaintResponseDTO> viewComplaintsCompleted(int residentId) {
		List<Complaint> findbyResident_ResidentIdAndStatusNot = complaintRepository.findByResident_ResidentIdAndStatus(residentId, ComplaintEnum.COMPLETED);
		
		if(findbyResident_ResidentIdAndStatusNot.isEmpty()) {
			throw new NoDataFoundException("No Complaint there with that Resident id"+residentId);
		}else {
		
		
				List<ComplaintResponseDTO> response=new ArrayList<ComplaintResponseDTO>();
				
				for(Complaint list:findbyResident_ResidentIdAndStatusNot) {
					
					ComplaintResponseDTO complaintResponseDTOFromCompaint = complaintBuilder.buildComplaintResponseDTOFromCompaint(list);
					
					response.add(complaintResponseDTOFromCompaint);
				}
				
				return response;
		}
	}

	@Override
	public List<ComplaintResponseDTO> viewAllCompaints() {
		
		List<Complaint> allComplaints = complaintRepository.findByStatusNot(ComplaintEnum.COMPLETED);
		
		if(allComplaints.isEmpty()) {
			System.out.println("entered to if block "+allComplaints);
			throw new NoDataFoundException("No Complaints Found ");
		}else {
				
				List<ComplaintResponseDTO> complaintResponse=new ArrayList<ComplaintResponseDTO>();
				
				for(Complaint list:allComplaints) {
					ComplaintResponseDTO complaintResponseDTOFromCompaint = complaintBuilder.buildComplaintResponseDTOFromCompaint(list);
					complaintResponse.add(complaintResponseDTOFromCompaint);
				}
				
				
				return complaintResponse;
				
		}
	}

	@Override
	public ComplaintResponseDTO updateComplaint(int complaintId, ComplaintUpdateRequestDTO complaintUpdate) {
		
		Complaint complaint = complaintRepository.findById(complaintId).orElseThrow(()-> new NoDataFoundException("No Complaint Found with "+complaintId+" Id"));
		
		
		complaint.setStatus(complaintUpdate.getStatus());
		
		Complaint updateComplaint = complaintRepository.save(complaint);
		
		
		return complaintBuilder.buildComplaintResponseDTOFromCompaint(updateComplaint);
	}

	
	
	

}
