import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DataReader {
    public static List<Mushroom> readData(String filename) {
        List<Mushroom> data = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                String label = parts[0];
                String[] attrs = new String[parts.length - 1];
                System.arraycopy(parts, 1, attrs, 0, attrs.length);
                data.add(new Mushroom(label, attrs));
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            System.exit(1);
        }
        return data;
    }
}