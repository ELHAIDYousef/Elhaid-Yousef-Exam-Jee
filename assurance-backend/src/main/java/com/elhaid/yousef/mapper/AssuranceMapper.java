package com.elhaid.yousef.mapper;

import com.elhaid.yousef.dto.*;
import com.elhaid.yousef.entity.*;
import org.springframework.stereotype.Service;

/**
 * @author ELHAID Yousef
 **/
@Service
public class AssuranceMapper {

    public ClientDTO fromClient(Client client) {
        ClientDTO dto = new ClientDTO();
        dto.setId(client.getId());
        dto.setNom(client.getNom());
        dto.setEmail(client.getEmail());
        return dto;
    }

    public Client toClient(ClientDTO dto) {
        Client client = new Client();
        client.setId(dto.getId());
        client.setNom(dto.getNom());
        client.setEmail(dto.getEmail());
        return client;
    }

    public ContratDTO fromContrat(Contrat contrat) {
        ContratDTO dto;
        if (contrat instanceof ContratAutomobile ca) {
            ContratAutomobileDTO autoDTO = new ContratAutomobileDTO();
            autoDTO.setNumeroImmatriculation(ca.getNumeroImmatriculation());
            autoDTO.setMarque(ca.getMarque());
            autoDTO.setModele(ca.getModele());
            autoDTO.setType("AUTO");
            dto = autoDTO;
        } else if (contrat instanceof ContratHabitation ch) {
            ContratHabitationDTO habDTO = new ContratHabitationDTO();
            habDTO.setTypeLogement(ch.getTypeLogement());
            habDTO.setAdresse(ch.getAdresse());
            habDTO.setSuperficie(ch.getSuperficie());
            habDTO.setType("HAB");
            dto = habDTO;
        } else {
            ContratSante cs = (ContratSante) contrat;
            ContratSanteDTO santeDTO = new ContratSanteDTO();
            santeDTO.setNiveauCouverture(cs.getNiveauCouverture());
            santeDTO.setNombrePersonnesCouvertes(cs.getNombrePersonnesCouvertes());
            santeDTO.setType("SAN");
            dto = santeDTO;
        }
        dto.setId(contrat.getId());
        dto.setDateSouscription(contrat.getDateSouscription());
        dto.setStatut(contrat.getStatut());
        dto.setDateValidation(contrat.getDateValidation());
        dto.setMontantCotisation(contrat.getMontantCotisation());
        dto.setDureeContrat(contrat.getDureeContrat());
        dto.setTauxCouverture(contrat.getTauxCouverture());
        if (contrat.getClient() != null) {
            dto.setClientId(contrat.getClient().getId());
            dto.setClientNom(contrat.getClient().getNom());
        }
        return dto;
    }

    public PaiementDTO fromPaiement(Paiement paiement) {
        PaiementDTO dto = new PaiementDTO();
        dto.setId(paiement.getId());
        dto.setDate(paiement.getDate());
        dto.setMontant(paiement.getMontant());
        dto.setType(paiement.getType());
        if (paiement.getContrat() != null) dto.setContratId(paiement.getContrat().getId());
        return dto;
    }
}