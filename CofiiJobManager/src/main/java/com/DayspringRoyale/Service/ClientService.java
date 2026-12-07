package com.DayspringRoyale.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.DayspringRoyale.Model.Client;
import com.DayspringRoyale.Repository.ClientRepository;

@Service
public class ClientService {
	@Autowired
	private ClientRepository repo;

	public Client createClient(Client client) {
		return repo.save(client);
		
	}

	public List<Client> getAllClients() {
		return repo.findAll();
	}

	public Optional<Client> getClientById(int id) {
		// TODO Auto-generated method stub
		return repo.findById(id);
	}
	
	
	

}
