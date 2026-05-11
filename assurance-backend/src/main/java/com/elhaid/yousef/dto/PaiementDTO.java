package com.elhaid.yousef.dto;

import com.elhaid.yousef.enums.TypePaiement;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * @author ELHAID Yousef
 **/
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaiementDTO {
    private Long id;
    private Date date;
    private double montant;
    private TypePaiement type;
    private Long contratId;
}