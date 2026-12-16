
package Adapter;

public class Client {

    public static void main(String[] args) {

        // Calculer l'aire et le périmètre d'un carré
        Carre carre = new Carre(10);

        System.out.println("L'aire du carré est : " + carre.Aire());
        System.out.println("Le périmètre du carré est : " + carre.Perimetre());


        // Calculer l'aire et le périmètre d'un rectangle
        AdaptRectangle adRectangle =
                new AdaptRectangle(new Rectangle(12, 2));

        System.out.println("L'aire du rectangle est : " + adRectangle.Aire());
        System.out.println("Le périmètre du rectangle est : " + adRectangle.Perimetre());


        // Calculer l'aire et le périmètre d'un trapèze
        AdaptTrapeze adTrapeze =
                new AdaptTrapeze(new Trapeze(10, 6, 3, 5, 3));

        System.out.println("L'aire du trapèze est : " + adTrapeze.Aire());
        System.out.println("Le périmètre du trapèze est : " + adTrapeze.Perimetre());

    }
}
