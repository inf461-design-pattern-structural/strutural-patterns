
package Bridge;

public class Triangle extends Forme {

    public Triangle(Couleur color) {
        super(color);
    }

    @Override
    public void colorier() {
        System.out.print("Triangle filled with ");
        couleur.RemplirCouleur();
    }
}
