package com.lenin.springcloud.msvc.client.repositories;

import org.springframework.data.repository.CrudRepository;

import com.lenin.springcloud.msvc.client.entities.Client;

public interface ClientRepository extends CrudRepository<Client, Long> {

}
