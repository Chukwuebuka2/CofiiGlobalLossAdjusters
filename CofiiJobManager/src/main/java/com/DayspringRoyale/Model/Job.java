package com.DayspringRoyale.Model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Job {

  public Job(String cleanedName, LocalDate startDate2, LocalDate endDate2) {
		// TODO Auto-generated constructor stub
	}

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
  private String policyNo;
  
  @Column
  private String claimNo;
  
  @Column
  @ManyToOne
  @JoinColumn
  private Client client;
 
  @Column
  private String JobDescrption;

  @Column
  private LocalDate startDate;

  @Column
  private LocalDate endDate;
  
  @Column
  private JobStatus status;
  
  @Column
  private PaymentStatus paymentStatus;

  @ManyToOne
  @JoinColumn(name = "staff_id", nullable = true)
  private Staff staff;
  
  @OneToMany(mappedBy = "job")
  private List<JobDocument> filename;


}
