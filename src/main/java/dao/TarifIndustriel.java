package dao;

import org.springframework.stereotype.Repository;

/**
 * Tarif destine aux clients industriels.
 */
@Repository("tarifIndustriel")
public class TarifIndustriel implements ITarifElectricite {

    @Override
    public double getPrixKwh() {
        return 0.9;
    }
}
