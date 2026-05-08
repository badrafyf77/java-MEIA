package presentation;

import dao.ITarifElectricite;
import dao.TarifDomestique;
import metier.FactureService;
import metier.IFacture;

/**
 * Mode 1: Instanciation statique (couplage fort).
 */
public class PresentationV1Statique {

    public static void main(String[] args) {
        ITarifElectricite tarif = new TarifDomestique();
        FactureService factureService = new FactureService();
        factureService.setTarifElectricite(tarif);

        IFacture facture = factureService;
        double montant = facture.calculerFacture(1200);
        System.out.println("[V1] Montant facture = " + montant + " MAD");
    }
}
