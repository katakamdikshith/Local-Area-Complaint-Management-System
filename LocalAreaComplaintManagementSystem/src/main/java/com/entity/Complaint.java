package com.entity;

import com.enums.ComplaintEnum;
import com.enums.ComplaintPriority;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="Complaints")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Complaint {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int complaintId;
	
	private String title;
	
	private String description;
	
	@Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
	@Builder.Default
	private ComplaintEnum status=ComplaintEnum.PENDING;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false, length = 20) 
	private ComplaintPriority priority;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name="Resident_Id")
	private Resident resident;

}
