package DocumentManagement;

import java.time.LocalDateTime;

public class AccessLogger {

    public void logAccess(User user, String document,
                          boolean granted) {

        System.out.println("\n--- ACCESS LOG ---");
        System.out.println("Date: " + LocalDateTime.now());
        System.out.println("User: " + user.getUsername());
        System.out.println("Document: " + document);

        if (granted) {
            System.out.println("Status: ACCESS GRANTED");
        } else {
            System.out.println("Status: ACCESS DENIED");
        }
    }
}