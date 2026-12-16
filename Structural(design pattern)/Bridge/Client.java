
package Bridge;

public class Client {

    public static void main(String[] args) {

        // Rectangle de couleur rouge
        Forme s1 = new Rectangle(new CouleurRouge());
        s1.colorier();

        // Cercle de couleur rouge
        Forme c1 = new Cercle(new CouleurRouge());
        c1.colorier();

        // Rectangle de couleur bleue
        Forme s2 = new Rectangle(new CouleurBleu());
        s2.colorier();

        // Cercle de couleur bleue
        Forme c2 = new Cercle(new CouleurBleu());
        c2.colorier();

        // Triangle de couleur verte
        Forme t1 = new Triangle(new CouleurVert());
        t1.colorier();

        // Triangle de couleur rouge
        Forme t2 = new Triangle(new CouleurRouge());
        t2.colorier();
    }
}
