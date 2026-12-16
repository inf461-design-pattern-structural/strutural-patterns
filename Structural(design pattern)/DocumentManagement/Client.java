package DocumentManagement;

public class Client {

    public static void main(String[] args) {

        User admin = new User("John", "ADMIN");
        User employee = new User("Mary", "EMPLOYEE");

        Document document = new DocumentProxy(
            "SalaryReport",
            "Confidential salary information.",
            "ADMIN"
        );

        System.out.println("ADMIN ACCESS:");
        document.open(admin);

        System.out.println("\nEMPLOYEE ACCESS:");
        document.open(employee);

        System.out.println("\nADMIN ACCESS AGAIN:");
        document.open(admin);
    }
}
