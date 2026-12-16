
package Composite;

import java.util.ArrayList;
import java.util.List;

public class Dossier extends Element {

    private List<Element> elements;

    public Dossier(String nom) {
        super(nom, "dossier");
        elements = new ArrayList<>();
    }

    @Override
    public void ajouter(Element element) {
        elements.add(element);
    }

    @Override
    public void supprimer(Element element) {
        elements.remove(element);
    }

    @Override
    public Element obtenir(int i) {
        return elements.get(i);
    }

    @Override
    public void decrire() {

        super.decrire();

        for (Element element : elements) {
            element.decrire();
        }
    }
}
