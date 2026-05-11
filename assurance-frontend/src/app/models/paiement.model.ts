export interface Paiement {
  id?: number;
  date?: string;
  montant: number;
  type: string;
  contratId: number;
}
