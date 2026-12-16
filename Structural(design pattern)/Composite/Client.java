

package Composite;

public class Client {

    public static void main(String[] args) {

        // Create files
        FichierTXT fichier1 = new FichierTXT("Notes");
        FichierPDF fichier2 = new FichierPDF("Rapport");
        FichierTXT fichier3 = new FichierTXT("Java");
        FichierPDF fichier4 = new FichierPDF("Devoir");

        // Create folders
        Dossier documents = new Dossier("Documents");
        Dossier school = new Dossier("Ecole");

        // Add files to the school folder
        school.ajouter(fichier3);
        school.ajouter(fichier4);

        // Add files and another folder to Documents
        documents.ajouter(fichier1);
        documents.ajouter(fichier2);
        documents.ajouter(school);

        // Display all contents
        System.out.println("=== FILE SYSTEM ===");
        documents.decrire();

        // Get an element from Documents
        System.out.println("\n=== SECOND ELEMENT ===");
        documents.obtenir(1).decrire();

        // Remove a file
        documents.supprimer(fichier1);

        // Display contents after removal
        System.out.println("\n=== AFTER DELETION ===");
        documents.decrire();
    }
}
