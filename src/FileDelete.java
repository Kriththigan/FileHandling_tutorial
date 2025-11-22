import java.io.File;
import java.io.IOException;
public class FileDelete {
    public static void main(String[] args){
        File file = new File("text.txt");
        if (file.exists()){
            file.delete();
            System.out.println("File deleted.");
        }
        else {
            System.out.println("File does not exist.");
        }
    }
}
