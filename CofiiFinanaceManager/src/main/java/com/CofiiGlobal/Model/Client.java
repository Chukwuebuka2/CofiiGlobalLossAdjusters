package com.CofiiGlobal.Model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.Data;

@Data
public class Client {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	
	@Column
	private String clientName;
	
	@Column
	private String clientEmail;
	
	@Column
	private String phoneNumber;
	
	@OneToMany(mappedBy = "job_id")
	@Column
	private List<JobWrapper> job;

}
