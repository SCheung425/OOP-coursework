import java.util.*;

public class CarCostCalculator {
    private static final Map<String, Integer> baseVehicleCosts = Map.of(
            "hatchback", 8000,
            "sedan", 12000,
            "convertible", 20000,
            "sport", 16000,
            "touring", 9000,
            "pickup", 20000,
            "eighteen wheeler", 35000
    );

    private static final Map<String, Integer> engineCost = Map.of(
            "petrol", 1000,
            "diesel", 2000,
            "electric", 5000
    );

    private static final Map<String, Integer> wheelCost = Map.of(
            "summer", 100,
            "winter", 120,
            "all-weather", 150
    );

    public static int calculate(Map<String, String> v) {
        int total = 0;

        String typeField = v.getOrDefault("type", "");
        String engineField = v.getOrDefault("engine", "");
        String wheelsField = v.getOrDefault("wheels", "");
        String manufacturer = v.getOrDefault("manufacturer", "");
        String color = v.getOrDefault("color", "");

        String mainType = "";
        String subtype = "";
        if (typeField.contains(",")) {
            String[] typeParts = typeField.split(",");
            mainType = typeParts[0].trim().toLowerCase();
            subtype = typeParts[1].trim().toLowerCase();
            total += baseVehicleCosts.getOrDefault(subtype, 0);
        }

        String engineFuel = "";
        String engineMfr = "";
        if (engineField.contains(",")) {
            String[] engineParts = engineField.split(",");
            engineMfr = engineParts[0].trim();
            engineFuel = engineParts[1].trim().toLowerCase();
            total += engineCost.getOrDefault(engineFuel, 0);
        }

        String wheelMfr = "";
        String wheelType = "";
        int wheelCount = 0;
        if (wheelsField.split(",").length == 3) {
            String[] wheelParts = wheelsField.split(",");
            wheelMfr = wheelParts[0].trim();
            wheelType = wheelParts[1].trim().toLowerCase();
            String wheelCountStr = wheelParts[2].trim();
            if (wheelCountStr.matches("\\d+")) {
                wheelCount = Integer.parseInt(wheelCountStr);
                int costPerWheel = wheelCost.getOrDefault(wheelType, 0);
                total += costPerWheel * wheelCount;
            }
        }

        // Custom cost adjustments
        if (manufacturer.equals("ACME") && wheelMfr.equals("ACME") && mainType.equals("car")) total -= 558;
        if (manufacturer.equals("ACME") && wheelType.equals("summer")) total += 714;
        if (manufacturer.equals("ACME") && engineMfr.equals("ACME") && mainType.equals("car")) total -= 992;
        if (mainType.equals("car") && engineFuel.equals("electric")) total -= 1059;

        return total;
    }
}