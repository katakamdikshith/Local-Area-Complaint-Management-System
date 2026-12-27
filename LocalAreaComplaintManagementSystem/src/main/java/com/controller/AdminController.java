package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dto.ComplaintResponseDTO;
import com.dto.ComplaintUpdateRequestDTO;
import com.entity.AreaAdmin;
import com.service.ComplaintService;
import com.serviceImpl.AdminService;

@RestController
@RequestMapping("/Admin")
public class AdminController {
	
	@Autowired
	AdminService adminService;
	
	@Autowired
	ComplaintService complaintService;
	
	@PostMapping("/addAdmin")
	public String addAdmin(@RequestBody AreaAdmin admin) {
		
		adminService.addAdmin(admin);
		
		return "Admin added Successfully....";
	}
	
	@GetMapping("/viewAllCompaints")
	public ResponseEntity<List<ComplaintResponseDTO>> viewAllCompaints(){
		
		List<ComplaintResponseDTO> viewAllCompaints = complaintService.viewAllCompaints();
		
		return new ResponseEntity<>(viewAllCompaints,HttpStatus.OK);
		
	}
	
	
	@PutMapping("/updateComplaint/{complaintId}")
	public ResponseEntity<ComplaintResponseDTO> updateComplaint(@PathVariable int complaintId,@RequestBody ComplaintUpdateRequestDTO complaintupdate){
		
		ComplaintResponseDTO updateComplaint = complaintService.updateComplaint(complaintId, complaintupdate);
		
		return new ResponseEntity<ComplaintResponseDTO> (updateComplaint,HttpStatus.OK);
		
	}
	

}
