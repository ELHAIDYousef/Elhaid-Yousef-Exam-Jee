package com.elhaid.yousef.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author ELHAID Yousef
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContratAutomobileDTO extends ContratDTO {
    private String numeroImmatriculation;
    private String marque;
    private String modele;
}