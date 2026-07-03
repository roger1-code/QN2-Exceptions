import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadFileSafe {
    public static void main(String[] args) throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader("data.txt"))) {
            String line = br.readLine();
            System.out.println(line);
        }
    }
}
