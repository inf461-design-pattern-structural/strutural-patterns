package DocumentManagement;

public class RealDocument implements Document {
    private String title;
    private String content;

    public RealDocument(String title, String content) {
        this.title = title;
        this.content = content;

        System.out.println("Loading document: " + title);
    }

    @Override
    public void open(User user) {
        System.out.println("Document opened: " + title);
        System.out.println("Content: " + content);
    }
}