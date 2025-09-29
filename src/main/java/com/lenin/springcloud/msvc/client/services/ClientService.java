package com.lenin.springcloud.msvc.client.services;

import java.util.List;
import java.util.Optional;

import com.lenin.springcloud.msvc.client.entities.Client;

public interface ClientService {

    List<Client> findAll();
    Optional<Client> findById(Long id);

}
