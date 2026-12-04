package com.DayspringRoyale.Model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "JobDocument")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JobDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int roleId;
    private String documentId;

    private String name;
    private String type;
    @Lob
    @Column(name = "imagedata",length = 1000)
    private byte[] imageData;
    
    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;

	public JobDocument(int jobId, String documentId) {
		super();
		this.roleId = jobId;
		this.documentId = documentId;
	}
    
    
}
