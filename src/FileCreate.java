import java.io.File;
import java.io.IOException;

public class FileCreate {
    public static void main(String[] args) {

        try {
            File file = new File("text.txt");
            boolean file_created = file.createNewFile();

            if (file_created) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists: " + file.getName());
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
