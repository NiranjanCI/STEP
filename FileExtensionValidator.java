import java.util.Scanner;

public class FileExtensionValidator {
    static String validateFileExtenion(String filename) {
        int index = filename.lastIndexOf(".");
        String ext = filename.substring(index + 1);

        if (index == -1) {
            return "Rejected - invalid file type";
        }

        if (ext.equalsIgnoreCase("pdf") || ext.equalsIgnoreCase("docx") || ext.equalsIgnoreCase("zip")) {
            return "Accepted";
        }

        return "Rejected - invalid file type";
    } 

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Filename:");
        System.out.println(validateFileExtenion(sc.nextLine()));
        sc.close();
    }
}
