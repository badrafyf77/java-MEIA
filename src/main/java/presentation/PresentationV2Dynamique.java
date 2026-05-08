package presentation;

import dao.ITarifElectricite;
import metier.FactureService;
import metier.IFacture;

import java.io.BufferedReader;
import java.io.FileReader;
import java.lang.reflect.Method;

/**
 * Mode 2: Instanciation dynamique avec reflection.
 */
public class PresentationV2Dynamique {

    public static void main(String[] args) throws Exception {
        String className;
        try (BufferedReader br = new BufferedReader(new FileReader("config.txt"))) {
            className = br.readLine();
        }

        Class<?> cDao = Class.forName(className);
        ITarifElectricite tarif = (ITarifElectricite) cDao.getDeclaredConstructor().newInstance();

        FactureService factureService = new FactureService();
        Method setter = FactureService.class.getMethod("setTarifElectricite", ITarifElectricite.class);
        setter.invoke(factureService, tarif);

        IFacture facture = factureService;
        double montant = facture.calculerFacture(1200);
        System.out.println("[V2] Classe chargee = " + className);
        System.out.println("[V2] Montant facture = " + montant + " MAD");
    }
}
