package presentation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import metier.IFacture;

/**
 * Mode 4: IoC Spring via annotations.
 */
public class PresentationV4Annotations {

    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext("dao", "metier");
        IFacture facture = context.getBean(IFacture.class);

        double montant = facture.calculerFacture(1200);
        System.out.println("[V4] Montant facture = " + montant + " MAD");
    }
}
