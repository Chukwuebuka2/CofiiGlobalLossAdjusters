package com.CofiiGlobal.feign;



import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.CofiiGlobal.Model.JobWrapper;

@FeignClient(name = "CofiiJobManager")
public interface JobManagerInterface {
	
	 @GetMapping("/job/{id}")
	  public ResponseEntity<JobWrapper> getJobById(@PathVariable long id);

}
