package dao;

import org.springframework.stereotype.Repository;

/**
 * Tarif destine aux clients domestiques.
 */
@Repository("tarifDomestique")
public class TarifDomestique implements ITarifElectricite {

    @Override
    public double getPrixKwh() {
        return 1.2;
    }
}
