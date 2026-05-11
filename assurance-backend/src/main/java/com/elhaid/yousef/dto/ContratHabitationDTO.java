package com.elhaid.yousef.dto;

import com.elhaid.yousef.enums.TypeLogement;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author ELHAID Yousef
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContratHabitationDTO extends ContratDTO {
    private TypeLogement typeLogement;
    private String adresse;
    private double superficie;
}