
package Decorator;

public class DefilementVertical extends DecorateurFenetre {

    public DefilementVertical(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void afficher() {
        fenetre.afficher();
        System.out.println("Défilement vertical activé.");
    }
}
