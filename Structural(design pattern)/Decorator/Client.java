
package Decorator;

public class Client {

    public static void main(String[] args) {

        // Simple window
        Fenetre f1 = new FenetreSimple("Welcome to Java");
        f1.afficher();

        System.out.println("--------------------------");

        // Window with vertical scrolling
        Fenetre f2 = new DefilementVertical(
                new FenetreSimple("This is a long text")
        );
        f2.afficher();

        System.out.println("--------------------------");

        // Window with horizontal scrolling
        Fenetre f3 = new DefilementHorizontal(
                new FenetreSimple("This is another long text")
        );
        f3.afficher();

        System.out.println("--------------------------");

        // Window with increased brightness
        Fenetre f4 = new Luminosite(
                new FenetreSimple("Brightness test"), 20
        );
        f4.afficher();

        System.out.println("--------------------------");

        // Window with decreased brightness
        Fenetre f5 = new Luminosite(
                new FenetreSimple("Brightness test"), -15
        );
        f5.afficher();

        System.out.println("--------------------------");

        // Combine multiple decorators
        Fenetre f6 = new DefilementVertical(
                new Luminosite(
                    new DefilementHorizontal(
                        new FenetreSimple("Complete decorated window")
                    ), 30
                )
        );

        f6.afficher();
    }
}

