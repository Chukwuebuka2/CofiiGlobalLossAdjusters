package com.DayspringRoyale.Model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Staff {

  public Staff(String cleanedFirstName, String cleanedLastName) {
		// TODO Auto-generated constructor stub
	}

  @Id
  @GeneratedValue(strategy = GenerationType.AUTO)
  private Long id;

  @Column
  private String firstName;

  @Column
  private String lastName;

  @OneToMany(mappedBy = "staff")
  @JsonIgnoreProperties("staff")
  private List<Job> jobs = new ArrayList<Job>();
  
  @Enumerated
  private StaffStatus status;

}
