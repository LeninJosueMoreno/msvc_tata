package com.lenin.springcloud.msvc.client.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.lenin.springcloud.msvc.client.entities.Client;
import com.lenin.springcloud.msvc.client.repositories.ClientRepository;



@Service
public class ClientServiceImpl implements ClientService {


    final private ClientRepository repository;

    public ClientServiceImpl(ClientRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Client> findAll() {
        return (List<Client>) repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Client> findById(Long id) {
        return repository.findById(id);
    }

    
    


    
  
  

    

}
