package com.DayspringRoyale.Controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.DayspringRoyale.Model.Job;
import com.DayspringRoyale.Model.JobCreateDTO;
import com.DayspringRoyale.Model.JobDocument;
import com.DayspringRoyale.Model.JobUpdateDTO;
import com.DayspringRoyale.Service.JobService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/jobs")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class JobController {

  @Autowired
  private JobService service;
  
  @PostMapping
  public ResponseEntity<Job> create(@Valid @RequestBody JobCreateDTO data) {

    Job createdJob = this.service.create(data);

    return new ResponseEntity<Job>(createdJob, HttpStatus.CREATED);
  }

  @PatchMapping("/{id}")
  public ResponseEntity<Job> assignStaff(@PathVariable Long id, @Valid @RequestBody JobUpdateDTO data) {
    Job updatedJob = this.service.updateJob(id, data);

    return new ResponseEntity<Job>(updatedJob, HttpStatus.OK);  
  }

  @GetMapping("/")
  public ResponseEntity<List<Job>> all() {
    List<Job> allJobs = this.service.all();

    return new ResponseEntity<>(allJobs, HttpStatus.OK);
  }

  @GetMapping("/{id}")
  public ResponseEntity<Job> findOne(@PathVariable Long id) {
    Optional<Job> maybeJob = this.service.findOne(id);

    if (maybeJob.isEmpty()) {
      throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Couldn't find job");
    }

    return new ResponseEntity<Job>(maybeJob.get(), HttpStatus.OK);
  }
  
  @PreAuthorize("isAuthenticated()")
  @GetMapping("/assignedJob")
  public ResponseEntity<List<Job>> filterByStaff(@RequestParam boolean assigned){
    List<Job> filteredJobs = this.service.filter(assigned);

    return new ResponseEntity<>(filteredJobs, HttpStatus.OK);
  }
  
  @PreAuthorize("hasRole('FEILD_OFFICER')")
  @PostMapping("/uploadDocuments")
  public List<String> uploadDocuments(@PathVariable int id, @RequestPart List<MultipartFile> documents){
	 return service.uploadDocuments(id, documents);
		 
	 }
  
  @GetMapping("/job/{id}")
  public ResponseEntity<?> getJobById(@PathVariable long id){
	 return new ResponseEntity<>(service.getJobById(id), HttpStatus.OK);
  	}
  }
 
