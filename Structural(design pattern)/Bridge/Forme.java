package Bridge;

public abstract class Forme {

    protected Couleur couleur;

    public Forme(Couleur color) {
        this.couleur = color;
    }

    public abstract void colorier();
}