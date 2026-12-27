package com.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Complaint;
import com.enums.ComplaintEnum;

public interface ComplaintRepository  extends JpaRepository<Complaint, Integer>{
	
	List<Complaint>findByResident_ResidentIdAndStatusNot(int resdientId,ComplaintEnum status);
	
	List<Complaint>findByResident_ResidentIdAndStatus(int resdientId,ComplaintEnum status);
	
	
	List<Complaint>findByStatusNot(ComplaintEnum status);
	
	
	
	
	

}
