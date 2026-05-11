package com.elhaid.yousef.service;

import com.elhaid.yousef.dto.*;
import com.elhaid.yousef.entity.*;
import com.elhaid.yousef.enums.StatutContrat;
import com.elhaid.yousef.mapper.AssuranceMapper;
import com.elhaid.yousef.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author ELHAID Yousef
 **/
@Service
@Transactional
public class AssuranceServiceImpl implements AssuranceService {

    @Autowired private ClientRepository clientRepository;
    @Autowired private ContratRepository contratRepository;
    @Autowired private PaiementRepository paiementRepository;
    @Autowired private AssuranceMapper mapper;

    @Override
    public ClientDTO saveClient(ClientDTO dto) {
        Client client = mapper.toClient(dto);
        return mapper.fromClient(clientRepository.save(client));
    }


    @Override
    public ClientDTO getClient(Long id) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Client non trouvé : " + id));
        return mapper.fromClient(client);
    }


    @Override
    public List<ClientDTO> getAllClients() {
        return clientRepository.findAll().stream()
                .map(mapper::fromClient)
                .collect(Collectors.toList());
    }



    @Override
    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }



    @Override
    public ContratDTO saveContrat(ContratDTO dto) {

        Client client = clientRepository.findById(dto.getClientId())
                .orElseThrow(() -> new RuntimeException("Client non trouvé"));

        Contrat contrat;

        if (dto instanceof ContratAutomobileDTO a) {
            ContratAutomobile ca = new ContratAutomobile();
            ca.setNumeroImmatriculation(a.getNumeroImmatriculation());
            ca.setMarque(a.getMarque());
            ca.setModele(a.getModele());
            contrat = ca;
        } else if (dto instanceof ContratHabitationDTO h) {
            ContratHabitation ch = new ContratHabitation();
            ch.setTypeLogement(h.getTypeLogement());
            ch.setAdresse(h.getAdresse());
            ch.setSuperficie(h.getSuperficie());
            contrat = ch;
        } else {
            ContratSanteDTO s = (ContratSanteDTO) dto;
            ContratSante cs = new ContratSante();
            cs.setNiveauCouverture(s.getNiveauCouverture());
            cs.setNombrePersonnesCouvertes(s.getNombrePersonnesCouvertes());
            contrat = cs;
        }

        contrat.setDateSouscription(new Date());
        contrat.setStatut(StatutContrat.EN_COURS);
        contrat.setMontantCotisation(dto.getMontantCotisation());
        contrat.setDureeContrat(dto.getDureeContrat());
        contrat.setTauxCouverture(dto.getTauxCouverture());
        contrat.setClient(client);
        return mapper.fromContrat(contratRepository.save(contrat));
    }


    @Override
    public ContratDTO getContrat(Long id) {
        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé : " + id));
        return mapper.fromContrat(contrat);
    }

    @Override
    public List<ContratDTO> getAllContrats() {
        return contratRepository.findAll().stream()
                .map(mapper::fromContrat)
                .collect(Collectors.toList());
    }

    @Override
    public List<ContratDTO> getContratsByClient(Long clientId) {
        return contratRepository.findByClientId(clientId).stream()
                .map(mapper::fromContrat)
                .collect(Collectors.toList());
    }

    @Override
    public ContratDTO validerContrat(Long id) {
        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));
        contrat.setStatut(StatutContrat.VALIDE);
        contrat.setDateValidation(new Date());
        return mapper.fromContrat(contratRepository.save(contrat));
    }

    @Override
    public ContratDTO resilierContrat(Long id) {
        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));
        contrat.setStatut(StatutContrat.RESILIE);
        return mapper.fromContrat(contratRepository.save(contrat));
    }

    @Override
    public PaiementDTO savePaiement(PaiementDTO dto) {
        Contrat contrat = contratRepository.findById(dto.getContratId())
                .orElseThrow(() -> new RuntimeException("Contrat non trouvé"));
        Paiement paiement = new Paiement();
        paiement.setDate(new Date());
        paiement.setMontant(dto.getMontant());
        paiement.setType(dto.getType());
        paiement.setContrat(contrat);
        return mapper.fromPaiement(paiementRepository.save(paiement));
    }


    @Override
    public List<PaiementDTO> getPaiementsByContrat(Long contratId) {
        return paiementRepository.findByContratId(contratId).stream()
                .map(mapper::fromPaiement)
                .collect(Collectors.toList());
    }
}