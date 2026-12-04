package com.DayspringRoyale.Feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

@FeignClient(name = "cofiistoragesystem")
public interface DocumentInterface {
	@PostMapping("/Files/upload")
	public String uploadImage(@RequestBody MultipartFile document);

}
