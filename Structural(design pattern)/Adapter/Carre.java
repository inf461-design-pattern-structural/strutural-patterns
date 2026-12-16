package Adapter;

public class Carre implements Icarre {

    public float cote;

    public Carre(float cote) {
        this.cote = cote;
    }

    @Override
    public float Aire() {
        return cote * cote;
    }

    @Override
    public float Perimetre() {
        return cote * 4;
    }
}