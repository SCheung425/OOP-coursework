import java.util.Map;
import java.util.Set;

public class CarValidator {
    private static final Set<String> validColors = Set.of("red", "green", "blue", "orange", "yellow", "purple", "pink", "black", "white", "silver", "gold");
    private static final Set<String> validManufacturers = Set.of("ACME", "Consolidated Products", "Goliath Inc");
    private static final Set<String> validFuelType = Set.of("diesel", "petrol", "electric");
    private static final Set<String> wheelTypes = Set.of("winter", "summer", "all-weather");

    public static boolean isValid(Map<String, String> v) {
        String[] required = {"color", "manufacturer", "type", "engine", "wheels"};
        for (String field : required) {
            if (!v.containsKey(field)) return false;
        }

        String color = v.get("color");
        String manufacturer = v.get("manufacturer");
        if (!validColors.contains(color.toLowerCase())) return false;
        // Case-insensitive manufacturer check
        boolean validManufacturer = validManufacturers.stream()
                .anyMatch(m -> m.equalsIgnoreCase(manufacturer));
        if (!validManufacturer) return false;

        String[] typeParts = v.get("type").split(",");
        if (typeParts.length != 2) return false;
        String mainType = typeParts[0].trim();
        String subType = typeParts[1].trim();

        if (mainType.equals("car") && !Set.of("hatchback", "sedan", "convertible").contains(subType)) return false;
        if (mainType.equals("truck") && !Set.of("pickup", "eighteen wheeler").contains(subType)) return false;
        if (mainType.equals("motorcycle") && !Set.of("sport", "touring").contains(subType)) return false;

        String[] engineParts = v.get("engine").split(",");
        if (engineParts.length != 2) return false;
        String engineFuel = engineParts[1].trim().toLowerCase();
        if (!validFuelType.contains(engineFuel)) return false;
        if (mainType.equals("motorcycle") && !engineFuel.equals("petrol")) return false;
        if (mainType.equals("truck") && engineFuel.equals("electric")) return false;

        String[] wheelParts = v.get("wheels").split(",");
        if (wheelParts.length != 3) return false;
        String wheelMfr = wheelParts[0].trim();
        String wheelType = wheelParts[1].trim().toLowerCase();
        String wheelCountStr = wheelParts[2].trim();
        if (!wheelTypes.contains(wheelType)) return false;
        if (!wheelCountStr.matches("\\d+")) return false;
        int wheelCount = Integer.parseInt(wheelCountStr);

        if (mainType.equals("car") && wheelCount != 4) return false;
        if (mainType.equals("motorcycle") && wheelCount != 2) return false;
        if (mainType.equals("truck")) {
            if (subType.equals("pickup") && !(wheelCount == 4 || wheelCount == 6)) return false;
            if (subType.equals("eighteen wheeler") && wheelCount != 18) return false;
        }

        if (mainType.equals("motorcycle") && wheelMfr.equalsIgnoreCase("Goliath Inc")) return false;
        if (mainType.equals("truck") && subType.equals("eighteen wheeler") && !wheelType.equalsIgnoreCase("summer")) return false;
        if (mainType.equals("car") && subType.equals("sedan") && color.equalsIgnoreCase("white")) return false;
        if (mainType.equals("truck") && subType.equals("pickup") && manufacturer.equals("Goliath Inc") && color.equalsIgnoreCase("pink")) return false;

        return true;
    }
}
