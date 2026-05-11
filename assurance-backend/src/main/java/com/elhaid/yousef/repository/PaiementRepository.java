package com.elhaid.yousef.repository;

import com.elhaid.yousef.entity.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;


/**
 * @author ELHAID Yousef
 **/
public interface PaiementRepository extends JpaRepository<Paiement, Long> {
}