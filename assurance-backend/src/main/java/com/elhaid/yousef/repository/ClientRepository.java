package com.elhaid.yousef.repository;

import com.elhaid.yousef.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author ELHAID Yousef
 **/
public interface ClientRepository extends JpaRepository<Client, Long> {
}