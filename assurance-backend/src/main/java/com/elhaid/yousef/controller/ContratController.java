package com.elhaid.yousef.controller;

import com.elhaid.yousef.dto.ContratDTO;
import com.elhaid.yousef.dto.PaiementDTO;
import com.elhaid.yousef.service.AssuranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ELHAID Yousef
 **/
@RestController
@RequestMapping("/api/contrats")
@CrossOrigin("*")
public class ContratController {

    @Autowired private AssuranceService service;

    @GetMapping
    public List<ContratDTO> getAll() {
        return service.getAllContrats();
    }


    @GetMapping("/{id}")
    public ContratDTO getById(@PathVariable Long id) {
        return service.getContrat(id);
    }


    @PostMapping
    public ContratDTO save(@RequestBody ContratDTO dto) {
        return service.saveContrat(dto);
    }


    @PutMapping("/{id}/valider")
    public ContratDTO valider(@PathVariable Long id) {
        return service.validerContrat(id);
    }


    @PutMapping("/{id}/resilier")
    public ContratDTO resilier(@PathVariable Long id) {
        return service.resilierContrat(id);
    }


    @GetMapping("/{id}/paiements")
    public List<PaiementDTO> getPaiements(@PathVariable Long id) {
        return service.getPaiementsByContrat(id);
    }
}