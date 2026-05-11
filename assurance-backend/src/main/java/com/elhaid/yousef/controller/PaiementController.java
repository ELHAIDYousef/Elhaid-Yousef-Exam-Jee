package com.elhaid.yousef.controller;

import com.elhaid.yousef.dto.PaiementDTO;
import com.elhaid.yousef.service.AssuranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ELHAID Yousef
 **/
@RestController
@RequestMapping("/api/paiements")
@CrossOrigin("*")
public class PaiementController {

    @Autowired private AssuranceService service;

    @PostMapping
    public PaiementDTO save(@RequestBody PaiementDTO dto) {
        return service.savePaiement(dto);
    }

    @GetMapping("/contrat/{id}")
    public List<PaiementDTO> getByContrat(@PathVariable Long id) {
        return service.getPaiementsByContrat(id);
    }

}