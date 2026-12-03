//IOException
import java.io.FileReader;
import java.io.IOException;

public class Main3 {
    public static void main(String[] args) {
        try {
            FileReader fr = new FileReader("abc.txt");
            System.out.println("File opened");
            fr.close();
        } catch (IOException e) {
             System.out.println(e);
            System.out.println("File read error");
        }
    }
}