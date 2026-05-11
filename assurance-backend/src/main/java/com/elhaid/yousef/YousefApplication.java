package com.elhaid.yousef;

import com.elhaid.yousef.entity.*;
import com.elhaid.yousef.enums.*;
import com.elhaid.yousef.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class YousefApplication {

	public static void main(String[] args) {
		SpringApplication.run(YousefApplication.class, args);
	}

	@Bean
	CommandLineRunner start(ClientRepository clientRepository,
							ContratRepository contratRepository,
							PaiementRepository paiementRepository) {
		return args -> {
			Client c1 = clientRepository.save(Client.builder()
					.nom("Yousef Elhaid").email("elhaidyousef@gmail.com").build());
			Client c2 = clientRepository.save(Client.builder()
					.nom("Ahmed").email("ahmed@gmail.com").build());
			Client c3 = clientRepository.save(Client.builder()
					.nom("Said").email("said@gmail.com").build());


			ContratAutomobile ca = new ContratAutomobile();
			ca.setDateSouscription(new java.util.Date());
			ca.setStatut(StatutContrat.EN_COURS);
			ca.setMontantCotisation(1200);
			ca.setDureeContrat(12);
			ca.setTauxCouverture(80);
			ca.setNumeroImmatriculation("12345-A-1");
			ca.setMarque("Toyota");
			ca.setModele("Yaris");
			ca.setClient(c1);
			contratRepository.save(ca);


			ContratHabitation ch = new ContratHabitation();
			ch.setDateSouscription(new java.util.Date());
			ch.setStatut(StatutContrat.VALIDE);
			ch.setDateValidation(new java.util.Date());
			ch.setMontantCotisation(800);
			ch.setDureeContrat(24);
			ch.setTauxCouverture(70);
			ch.setTypeLogement(TypeLogement.APPARTEMENT);
			ch.setAdresse("12 Rue Hassan II, Casablanca");
			ch.setSuperficie(90);
			ch.setClient(c2);
			contratRepository.save(ch);


			ContratSante cs = new ContratSante();
			cs.setDateSouscription(new java.util.Date());
			cs.setStatut(StatutContrat.EN_COURS);
			cs.setMontantCotisation(500);
			cs.setDureeContrat(12);
			cs.setTauxCouverture(90);
			cs.setNiveauCouverture(NiveauCouverture.PREMIUM);
			cs.setNombrePersonnesCouvertes(4);
			cs.setClient(c3);
			contratRepository.save(cs);


			paiementRepository.save(Paiement.builder()
					.date(new java.util.Date()).montant(100)
					.type(TypePaiement.MENSUALITE).contrat(ca).build());

			paiementRepository.save(Paiement.builder()
					.date(new java.util.Date()).montant(100)
					.type(TypePaiement.MENSUALITE).contrat(ca).build());

			paiementRepository.save(Paiement.builder()
					.date(new java.util.Date()).montant(800)
					.type(TypePaiement.PAIEMENT_ANNUEL).contrat(ch).build());
		};
	}
}