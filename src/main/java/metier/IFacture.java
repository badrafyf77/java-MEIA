package metier;

/**
 * Contrat metier pour calculer une facture.
 */
public interface IFacture {
    double calculerFacture(double quantiteKwh);
}
