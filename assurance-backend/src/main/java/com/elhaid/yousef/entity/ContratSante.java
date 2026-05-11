package com.elhaid.yousef.entity;

import com.elhaid.yousef.enums.NiveauCouverture;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
@DiscriminatorValue("SAN")
public class ContratSante extends Contrat {
    @Enumerated(EnumType.STRING)
    private NiveauCouverture niveauCouverture;
    private int nombrePersonnesCouvertes;
}