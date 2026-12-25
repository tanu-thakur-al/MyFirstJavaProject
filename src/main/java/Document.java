
public class Document {

    String documentName;
    String extension;
    int documentId;

    // Constructor
    public Document(String documentName, String extension, int documentId) {
        this.documentName = documentName;
        this.extension = extension;
        this.documentId = documentId;
    }

    // Method
    public void displayDocument() {
        System.out.println("Document Name: " + documentName);
        System.out.println("Extension: " + extension);
        System.out.println("Document ID: " + documentId);
    }
}

