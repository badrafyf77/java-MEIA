package metier;

import dao.ITarifElectricite;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * Service metier qui calcule la facture a partir d'un tarif.
 */
@Service("factureService")
public class FactureService implements IFacture {

    private ITarifElectricite tarifElectricite;

    @Override
    public double calculerFacture(double quantiteKwh) {
        if (tarifElectricite == null) {
            throw new IllegalStateException("Aucun tarif n'a ete injecte dans FactureService.");
        }
        return quantiteKwh * tarifElectricite.getPrixKwh();
    }

    @Autowired
    @Qualifier("tarifDomestique")
    public void setTarifElectricite(ITarifElectricite tarifElectricite) {
        this.tarifElectricite = tarifElectricite;
    }
}
