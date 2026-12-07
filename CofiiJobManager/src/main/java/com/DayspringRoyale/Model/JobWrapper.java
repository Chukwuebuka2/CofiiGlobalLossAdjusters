package com.DayspringRoyale.Model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class JobWrapper {
	
	 @Id
	  @GeneratedValue(strategy = GenerationType.AUTO)
	  private Long id;

	  @Column
	  private String name;
	  
	  @Column
	  private String clientName;
	  
	  @Column
	  private String job;
	  
	  @Column
	  private String JobDescrption;

	  @Column
	  private LocalDate startDate;

	  @Column
	  private LocalDate endDate;
	  
	  @Column
	  private JobStatus status;
	  
	  @Column
	  @ManyToOne
	  @JoinColumn
	  private Client client;

}
