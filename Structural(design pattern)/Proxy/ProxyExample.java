
package Proxy;

public class ProxyExample {

    public static void main(String[] args) {

        // Create three proxy images
        Image image1 = new ProxyImage("HiRes_10MB_Photo1");
        Image image2 = new ProxyImage("HiRes_10MB_Photo2");
        Image image3 = new ProxyImage("HiRes_10MB_Photo3");

        // Display images
        image1.displayImage();
        image2.displayImage();
        image1.displayImage();

        // image3 is never loaded because it is never displayed
    }
}
