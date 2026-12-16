package Bridge;

public class Rectangle extends Forme {

    public Rectangle(Couleur color) {
        super(color);
    }

    @Override
    public void colorier() {
        System.out.print("Rectangle filled with ");
        couleur.RemplirCouleur();
    }
}