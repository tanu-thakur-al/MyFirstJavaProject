
public class Main {

    public static void main(String[] args) {

        // Creating Folder object
        Folder folder1 = new Folder("Java Notes", 101);

        // Creating Document object
        Document document1 = new Document("Introduction", "pdf", 1);

        // Display folder details
        folder1.displayFolder();

        System.out.println("----------------");

        // Display document details
        document1.displayDocument();
    }
}

