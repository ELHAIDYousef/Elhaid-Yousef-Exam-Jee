package com.elhaid.yousef.repository;

import com.elhaid.yousef.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author ELHAID Yousef
 **/
public interface ClientRepository extends JpaRepository<Client, Long> {
    List<Client> findByNomContainsIgnoreCase(String nom);
}