
public class Folder {

    String folderName;
    int folderId;

    // Constructor
    public Folder(String folderName, int folderId) {
        this.folderName = folderName;
        this.folderId = folderId;
    }

    // Method
    public void displayFolder() {
        System.out.println("Folder Name: " + folderName);
        System.out.println("Folder ID: " + folderId);
    }
}

