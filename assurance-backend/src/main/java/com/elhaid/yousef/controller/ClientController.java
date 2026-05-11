package com.elhaid.yousef.controller;

import com.elhaid.yousef.dto.ClientDTO;
import com.elhaid.yousef.dto.ContratDTO;
import com.elhaid.yousef.service.AssuranceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * @author ELHAID Yousef
 **/
@RestController
@RequestMapping("/api/clients")
@CrossOrigin("*")
public class ClientController {

    @Autowired private AssuranceService service;

    @GetMapping
    public List<ClientDTO> getAll() {
        return service.getAllClients();
    }

    @GetMapping("/{id}")
    public ClientDTO getById(@PathVariable Long id) {
        return service.getClient(id);
    }

    @PostMapping
    public ClientDTO save(@RequestBody ClientDTO dto) {
        return service.saveClient(dto);
    }


    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteClient(id);
    }

    @GetMapping("/{id}/contrats")
    public List<ContratDTO> getContrats(@PathVariable Long id) {
        return service.getContratsByClient(id);

    }
}