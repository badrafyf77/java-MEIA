package presentation;

import metier.IFacture;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Mode 3: IoC Spring via configuration XML.
 */
public class PresentationV3SpringXML {

    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
        IFacture facture = context.getBean(IFacture.class);

        double montant = facture.calculerFacture(1200);
        System.out.println("[V3] Montant facture = " + montant + " MAD");
    }
}
