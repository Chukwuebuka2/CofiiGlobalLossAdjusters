package com.DayspringRoyale.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.DayspringRoyale.Model.Client;
import com.DayspringRoyale.Service.ClientService;

@RestController
@RequestMapping("/client")
@CrossOrigin
@PreAuthorize("hasAnyRole('SUPER_ADMIN', 'ADMIN')")
public class ClientController {
	
	@Autowired
	private ClientService service;
	
	@PutMapping("/create")
	public ResponseEntity<String> createClient(@RequestBody Client client){
			service.createClient(client);
		return new ResponseEntity<>("Client Created", HttpStatus.OK);
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Client>> getAllClient(){
		List<Client> client = service.getAllClients();
		return new ResponseEntity<>(client, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<?> getClientById(@PathVariable int id){
		Optional<Client> client = service.getClientById(id);
		
		if(client.isPresent())
			return new ResponseEntity<>(client, HttpStatus.FOUND);
		else
			return new ResponseEntity<>("Client not Found", HttpStatus.NOT_FOUND);
	}

}
