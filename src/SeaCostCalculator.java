import java.util.*;

public class SeaCostCalculator {
    private static final Map<String, Integer> baseCosts = Map.of(
            "frigate", 100000,
            "xebec", 5000,
            "schooner", 10000,
            "jetski", 1000,
            "yacht", 50000,
            "cargo ship", 100000
    );

    private static final Map<String, Integer> engineCosts = Map.of(
            "petrol", 1000,
            "diesel", 2000
    );

    private static final Map<String, Integer> sailCosts = Map.of(
            "canvas", 500,
            "nylon", 350,
            "mylar", 900
    );

    public static int calculate(Map<String, String> v) {
        int total = 0;

        String typeField = v.getOrDefault("type", "");
        String engineField = v.getOrDefault("engine", "");
        String sailsField = v.getOrDefault("sails", "");
        String manufacturer = v.getOrDefault("manufacturer", "");
        String color = v.getOrDefault("color", "");

        String subtype = "";
        if (typeField.contains(",")) {
            String[] parts = typeField.split(",");
            subtype = parts[1].trim().toLowerCase();
            total += baseCosts.getOrDefault(subtype, 0);
        }

        String fuel = "";
        if (engineField.contains(",")) {
            String[] parts = engineField.split(",");
            fuel = parts[1].trim().toLowerCase();
            total += engineCosts.getOrDefault(fuel, 0);
        }

        String sailMaterial = "";
        int sailCount = 0;
        if (sailsField.split(",").length == 3) {
            String[] parts = sailsField.split(",");
            sailMaterial = parts[1].trim().toLowerCase();
            String countStr = parts[2].trim();
            if (countStr.matches("\\d+")) {
                sailCount = Integer.parseInt(countStr);
                total += sailCosts.getOrDefault(sailMaterial, 0) * sailCount;
            }
        }

        // Custom cost adjustments
        if (subtype.equals("schooner") && sailMaterial.equals("mylar")) total -= 1401;
        if (subtype.equals("cargo ship") && manufacturer.equals("ACME")) total -= 10926;
        if ((subtype.equals("jetski") || subtype.equals("yacht") || subtype.equals("cargo ship")) && fuel.equals("petrol")) total -= 1062;
        if (subtype.equals("jetski") && Set.of("purple", "black", "red").contains(color)) total -= 478;

        return total;
    }
}


