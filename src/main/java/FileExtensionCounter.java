public class FileExtensionCounter {

    public static void main(String[] args) {

        String[] files = {
            "resume.pdf",
            "notes.docx",
            "photo.png",
            "assignment.pdf",
            "report.docx",
            "logo.png",
            "book.pdf",
                "presentation.pdf"
        };

        int pdfCount = 0;
        int docxCount = 0;
        int pngCount = 0;

        for (String file : files) {

            if (file.endsWith(".pdf")) {
                pdfCount++;
            } else if (file.endsWith(".docx")) {
                docxCount++;
            } else if (file.endsWith(".png")) {
                pngCount++;
            }
        }

        System.out.println("PDF: " + pdfCount);
        System.out.println("DOCX: " + docxCount);
        System.out.println("PNG: " + pngCount);
    }
}
