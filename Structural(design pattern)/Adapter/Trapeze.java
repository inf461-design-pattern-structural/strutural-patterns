
package Adapter;

public class Trapeze {

    public float grandeBase;
    public float petiteBase;
    public float cote1;
    public float cote2;
    public float hauteur;

    public Trapeze(float grandeBase, float petiteBase,
                   float cote1, float cote2, float hauteur) {

        this.grandeBase = grandeBase;
        this.petiteBase = petiteBase;
        this.cote1 = cote1;
        this.cote2 = cote2;
        this.hauteur = hauteur;
    }

    public float Aire() {
        return ((grandeBase + petiteBase) * hauteur) / 2.0f;
    }

    public float Perimetre() {
        return grandeBase + petiteBase + cote1 + cote2;
    }
}

