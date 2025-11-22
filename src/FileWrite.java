import java.io.FileWriter;
import java.io.IOException;
public class FileWrite {
    public static void main(String[] args){
        try {
            FileWriter myWriter = new FileWriter("text.txt");
            myWriter.write("This is what I want to write into the file.");
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
        }
        catch (IOException e){
            System.out.println("An error occured.");
        }
    }
}
