
package Decorator;

public class Luminosite extends DecorateurFenetre {

    private int variation;

    public Luminosite(Fenetre fenetre, int variation) {
        super(fenetre);
        this.variation = variation;
    }

    @Override
    public void afficher() {
        fenetre.afficher();

        if (variation > 0) {
            System.out.println("Luminosité augmentée de " + variation + "%.");
        } else if (variation < 0) {
            System.out.println("Luminosité diminuée de " + Math.abs(variation) + "%.");
        } else {
            System.out.println("Luminosité inchangée.");
        }
    }
}
