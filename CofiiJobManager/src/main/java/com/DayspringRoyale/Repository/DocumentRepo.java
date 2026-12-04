package com.DayspringRoyale.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.DayspringRoyale.Model.JobDocument;

@Repository
public interface DocumentRepo extends JpaRepository<JobDocument, Integer> {

}
