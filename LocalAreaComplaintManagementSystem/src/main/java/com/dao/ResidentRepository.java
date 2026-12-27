package com.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.entity.Resident;

public interface ResidentRepository extends JpaRepository<Resident,Integer> {

}
