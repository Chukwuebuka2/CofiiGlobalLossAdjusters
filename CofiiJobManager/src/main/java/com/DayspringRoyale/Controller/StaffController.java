package com.DayspringRoyale.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.DayspringRoyale.Model.Staff;
import com.DayspringRoyale.Model.StaffDTO;
import com.DayspringRoyale.Service.StaffService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/staff")
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class StaffController {
    @Autowired
    private StaffService service;
    

    @GetMapping("/")
    public ResponseEntity<List<Staff>> allStaff(){
      List<Staff> allStaff = this.service.all();
      
      return new ResponseEntity<List<Staff>>(allStaff, HttpStatus.OK);
    }

    @GetMapping("/availablestaff")
    public ResponseEntity<List<Staff>> availableStaff (){
      List<Staff> availableStaff = this.service.findAvailableStaff();

      return new ResponseEntity<List<Staff>>(availableStaff, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Staff> findOne(@PathVariable Long id) {
      Optional<Staff> maybeStaff = this.service.findOne(id);

      if(maybeStaff.isEmpty()) {
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Couldn't find Staff");
      }

      return new ResponseEntity<Staff>(maybeStaff.get(), HttpStatus.OK);
    }

    @PostMapping("/createstaff")
    public ResponseEntity<Staff> createStaff(@Valid @RequestBody StaffDTO data) {
      Staff createdStaff = this.service.createStaff(data);

      return new ResponseEntity<Staff>(createdStaff,HttpStatus.CREATED);
    }
}
