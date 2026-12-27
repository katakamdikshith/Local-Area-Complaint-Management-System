package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dto.ComplaintRequestDTO;
import com.dto.ComplaintResponseDTO;
import com.dto.ResidentRequestDTO;
import com.dto.ResidentResponseDTO;
import com.service.ComplaintService;
import com.service.ResidentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/Resident")
@RequiredArgsConstructor
public class ResidentController {
	
	final ResidentService residentService;
	
    final ComplaintService complaintService;

	@PostMapping("/login")
	public ResponseEntity<ResidentResponseDTO> addResident(@RequestBody ResidentRequestDTO residentRequestDTO){
		
		ResidentResponseDTO residentResponseDTO = residentService.addResident(residentRequestDTO);
		
		return new ResponseEntity<ResidentResponseDTO>(residentResponseDTO,HttpStatus.CREATED);
	}
	
	@PostMapping("/submitComplaint")
	public ResponseEntity<ComplaintResponseDTO> submitComplaint(@RequestBody ComplaintRequestDTO complaintRequestDTO){
		
		ComplaintResponseDTO complaintResponseDTO = complaintService.submitComplaint(complaintRequestDTO);
		
		return new ResponseEntity<ComplaintResponseDTO>(complaintResponseDTO,HttpStatus.CREATED);
	}
	
	@GetMapping("/viewComplaint/{id}")
	public ResponseEntity<List<ComplaintResponseDTO>> viewComplaints(@PathVariable int id){
		List<ComplaintResponseDTO> viewComplaints = complaintService.viewComplaints(id);
		
		return new ResponseEntity<List<ComplaintResponseDTO>>(viewComplaints,HttpStatus.OK);
	}
	
	@GetMapping("/viewComplaintsCompleted/{id}")
	public ResponseEntity<List<ComplaintResponseDTO>> viewComplaintsCompleted (@PathVariable int id){
		List<ComplaintResponseDTO> viewComplaints = complaintService.viewComplaintsCompleted(id);
		
		return new ResponseEntity<List<ComplaintResponseDTO>>(viewComplaints,HttpStatus.OK);
	}
	
	

}
