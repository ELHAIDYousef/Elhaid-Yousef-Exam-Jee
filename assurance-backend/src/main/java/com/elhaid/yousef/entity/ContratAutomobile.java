package com.elhaid.yousef.entity;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author ELHAID Yousef
 **/
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@DiscriminatorValue("AUTO")
public class ContratAutomobile extends Contrat {
    private String numeroImmatriculation;
    private String marque;
    private String modele;
}
