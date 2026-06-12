import java.io.File;
import java.io.IOException;

public class FileClass2 {
    public static void main(String[] args) throws IOException {

        String p1 = "F:\\FileHandling\\File1.txt";

        File f1 = new File(p1);

        // Check whether file exists
        System.out.println("File Exists : " + f1.exists());

        // Delete the file
        if(f1.delete()) {
            System.out.println("File Deleted Successfully");
        }
        else {
            System.out.println("File Deletion Failed");
        }

        // Verify deletion
        System.out.println("File Exists After Deletion : " + f1.exists());
    }
}