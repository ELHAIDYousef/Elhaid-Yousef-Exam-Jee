package com.elhaid.yousef.repository;

import com.elhaid.yousef.entity.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author ELHAID Yousef
 **/
public interface PaiementRepository extends JpaRepository<Paiement, Long> {
    List<Paiement> findByContratId(Long contratId);
}