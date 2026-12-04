package com.CofiiGlobal.service;


import com.CofiiGlobal.CofiistoragesystemApplication;
import com.CofiiGlobal.entity.ImageData;
import com.CofiiGlobal.respository.StorageRepository;
import com.CofiiGlobal.util.ImageUtils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Optional;

@Service
public class StorageService {

	@Autowired
    private StorageRepository repo;

    public String uploadImage(MultipartFile file) throws IOException {

        ImageData imageData = repo.save(ImageData.builder()
                .name(file.getOriginalFilename())
                .type(file.getContentType())
                .imageData(ImageUtils.compressImage(file.getBytes())).build());
        if (imageData != null) {
            return "file uploaded successfully : " + file.getOriginalFilename();
        }
        return null;
    }

    public byte[] downloadImage(String fileName){
        Optional<ImageData> dbImageData = repo.findByName(fileName);
        byte[] images=ImageUtils.decompressImage(dbImageData.get().getImageData());
        return images;
    }

	public Optional<ImageData> getImageById(long id) {
		return repo.findById(id);
	}
}
