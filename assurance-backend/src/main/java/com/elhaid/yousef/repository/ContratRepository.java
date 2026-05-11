package com.elhaid.yousef.repository;

import com.elhaid.yousef.entity.Contrat;
import com.elhaid.yousef.enums.StatutContrat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * @author ELHAID Yousef
 **/
public interface ContratRepository extends JpaRepository<Contrat, Long> {
    List<Contrat> findByClientId(Long clientId);
    List<Contrat> findByStatut(StatutContrat statut);
}