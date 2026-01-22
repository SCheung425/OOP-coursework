import java.util.*;
import java.io.*;

public class InputParser {
    public static List<Map<String, String>> parse(InputStream input) {
        Scanner scanner = new Scanner(input);
        List<Map<String, String>> vehicles = new ArrayList<>();
        Map<String, String> current = new HashMap<>();

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                if (!current.isEmpty()) {
                    vehicles.add(new HashMap<>(current));
                    current.clear();
                }
            } else {
                String[] parts = line.split(":", 2);
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String value = parts[1].trim();
                    current.put(key, value);
                }
            }
        }

        if (!current.isEmpty()) {
            vehicles.add(current);
        }

        return vehicles;
    }
}
