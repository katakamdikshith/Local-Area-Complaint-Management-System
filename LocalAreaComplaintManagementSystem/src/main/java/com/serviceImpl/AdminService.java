package com.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.AdminRepository;
import com.entity.AreaAdmin;

@Service
public class AdminService {
	
	@Autowired
	AdminRepository adminRepository;

	public void addAdmin(AreaAdmin admin) {
		
		adminRepository.save(admin);
		
	}
	

}
