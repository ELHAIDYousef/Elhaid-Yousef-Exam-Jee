export interface Contrat {
  id?: number;
  type: string;
  dateSouscription?: string;
  statut?: string;
  dateValidation?: string;
  montantCotisation: number;
  dureeContrat: number;
  tauxCouverture: number;
  clientId: number;
  clientNom?: string;
  numeroImmatriculation?: string;
  marque?: string;
  modele?: string;
  typeLogement?: string;
  adresse?: string;
  superficie?: number;
  niveauCouverture?: string;
  nombrePersonnesCouvertes?: number;
}
