package DocumentManagement;

public class DocumentProxy implements Document {

    private String title;
    private String content;
    private String requiredRole;

    private RealDocument realDocument;
    private AccessLogger logger;

    public DocumentProxy(String title, String content,
                         String requiredRole) {

        this.title = title;
        this.content = content;
        this.requiredRole = requiredRole;
        this.logger = new AccessLogger();
    }

    @Override
    public void open(User user) {

        if (user.getRole().equals(requiredRole)) {

            logger.logAccess(user, title, true);

            if (realDocument == null) {
                realDocument = new RealDocument(title, content);
            }

            realDocument.open(user);

        } else {

            logger.logAccess(user, title, false);

            System.out.println(
                "Sorry, " + user.getUsername()
                + ". You are not authorized to open this document."
            );
        }
    }
}