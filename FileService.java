import java.io.FileReader;
import java.io.IOException;

public class FileService {

    // Method demonstrating checked exception
    public static void readFile(String fileName) throws IOException {
        FileReader reader = null;

        try {
            reader = new FileReader(fileName);
            System.out.println("File opened successfully.");
        } finally {
            // Cleanup using finally
            if (reader != null) {
                reader.close();
                System.out.println("File closed.");
            }
        }
    }
}
