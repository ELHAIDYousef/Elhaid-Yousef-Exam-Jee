package com.elhaid.yousef.dto;

import com.elhaid.yousef.enums.NiveauCouverture;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author ELHAID Yousef
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContratSanteDTO extends ContratDTO {
    private NiveauCouverture niveauCouverture;
    private int nombrePersonnesCouvertes;
}