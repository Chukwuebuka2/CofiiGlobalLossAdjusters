package com.CofiiGlobal.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.CofiiGlobal.Model.JobWrapper;

@Repository
public interface JobWrapperRepo extends JpaRepository<JobWrapper, Integer>{

}
