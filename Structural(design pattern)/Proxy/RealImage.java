
package Proxy;

public class RealImage implements Image {

    private String filename;

    public RealImage(String filename) {
        this.filename = filename;
        loadImageFromDisk();
    }

    private void loadImageFromDisk() {
        System.out.println("Chargement de " + filename);
        // Operation potentially expensive in time
    }

    @Override
    public void displayImage() {
        System.out.println("Affichage de " + filename);
    }
}
