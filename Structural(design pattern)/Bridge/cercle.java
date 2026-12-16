package Bridge;

public class Cercle extends Forme {

    public Cercle(Couleur color) {
        super(color);
    }

    @Override
    public void colorier() {
        System.out.print("Circle filled with ");
        couleur.RemplirCouleur();
    }
}