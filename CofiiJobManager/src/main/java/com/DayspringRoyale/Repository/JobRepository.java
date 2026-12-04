package com.DayspringRoyale.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.DayspringRoyale.Model.Job;


public interface JobRepository extends JpaRepository<Job, Long> {
  
}
