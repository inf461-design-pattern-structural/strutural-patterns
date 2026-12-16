
package Decorator;

public class DefilementHorizontal extends DecorateurFenetre {

    public DefilementHorizontal(Fenetre fenetre) {
        super(fenetre);
    }

    @Override
    public void afficher() {
        fenetre.afficher();
        System.out.println("Défilement horizontal activé.");
    }
}
