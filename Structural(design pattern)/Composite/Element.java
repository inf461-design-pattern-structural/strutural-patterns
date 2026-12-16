
package Composite;

public abstract class Element {

    protected String nom;
    protected String type;

    public Element(String nom, String type) {
        this.nom = nom;
        this.type = type;
    }

    public void decrire() {
        System.out.println("Nom : " + nom + " | Type : " + type);
    }

    public void ajouter(Element element) {
        throw new UnsupportedOperationException(
            "Impossible d'ajouter un élément à un fichier."
        );
    }

    public void supprimer(Element element) {
        throw new UnsupportedOperationException(
            "Impossible de supprimer un élément d'un fichier."
        );
    }

    public Element obtenir(int i) {
        throw new UnsupportedOperationException(
            "Un fichier ne contient aucun élément."
        );
    }
}
