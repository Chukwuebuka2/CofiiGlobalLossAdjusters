package com.CofiiGlobal.controller;

import java.io.File;
import java.io.IOException;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.CofiiGlobal.entity.ImageData;
import com.CofiiGlobal.service.StorageService;

@RestController
@RequestMapping("/Files")
public class FileController {
	
	@Autowired
	private StorageService service;
	
	@PostMapping("/upload")
	public ResponseEntity<String> uploadImage(@RequestBody MultipartFile document){
		try {
			service.uploadImage(document);
			return new ResponseEntity<>("Successful", HttpStatus.OK);
		} catch (IOException e) {
			e.printStackTrace();
			return new ResponseEntity<>("failed", HttpStatus.BAD_REQUEST);
		}
		
	}
	
	@GetMapping("/getimage/{id}")
	public ResponseEntity<?> getImageById(@PathVariable long id){
		
		Optional<ImageData> document = service.getImageById(id);
		if(document.isPresent())
			return new ResponseEntity<>(document,HttpStatus.FOUND);
		else
			return new ResponseEntity<>("Document Not Found", HttpStatus.NOT_FOUND);
	}

}
