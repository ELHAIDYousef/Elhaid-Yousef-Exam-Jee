package com.elhaid.yousef.service;

import com.elhaid.yousef.dto.*;

import java.util.List;

/**
 * @author ELHAID Yousef
 **/
public interface AssuranceService {
    ClientDTO saveClient(ClientDTO dto);
    ClientDTO getClient(Long id);
    List<ClientDTO> getAllClients();
    void deleteClient(Long id);

    ContratDTO saveContrat(ContratDTO dto);
    ContratDTO getContrat(Long id);
    List<ContratDTO> getAllContrats();
    List<ContratDTO> getContratsByClient(Long clientId);
    ContratDTO validerContrat(Long id);
    ContratDTO resilierContrat(Long id);

    PaiementDTO savePaiement(PaiementDTO dto);
    List<PaiementDTO> getPaiementsByContrat(Long contratId);
}