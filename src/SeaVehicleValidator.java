import java.util.*;

public class SeaVehicleValidator {
    private static final Set<String> validColors = Set.of("red", "green", "blue", "orange", "yellow", "purple", "pink", "black", "white", "silver", "gold");
    private static final Set<String> validManufacturers = Set.of("ACME", "Consolidated Products", "Goliath Inc");
    private static final Set<String> validFuelTypes = Set.of("diesel", "petrol", "electric");
    private static final Set<String> validSailMaterials = Set.of("canvas", "nylon", "mylar");

    public static boolean isValid(Map<String, String> v) {
        if (!v.containsKey("color") || !validColors.contains(v.get("color").toLowerCase())) return false;
        if (!v.containsKey("manufacturer") || !validManufacturers.contains(v.get("manufacturer"))) return false;
        if (!v.containsKey("type")) return false;

        String[] typeParts = v.get("type").split(",");
        if (typeParts.length != 2) return false;
        String mainType = typeParts[0].trim().toLowerCase();
        String subType = typeParts[1].trim().toLowerCase();

        if (mainType.equals("sailing vessel")) {
            if (!Set.of("frigate", "schooner", "xebec").contains(subType)) return false;
            if (!v.containsKey("sails") || v.containsKey("engine")) return false; // Sailing vessels require sails, no engine
        } else if (mainType.equals("powered vessel")) {
            if (!Set.of("jetski", "yacht", "cargo ship").contains(subType)) return false;
            if (!v.containsKey("engine") || v.containsKey("sails")) return false; // Powered vessels require engine, no sails
        } else {
            return false; // Invalid main type
        }

        // Custom rules
        if (subType.equals("schooner") && v.get("color").equalsIgnoreCase("blue")) return false;
        if (subType.equals("xebec") && !v.get("manufacturer").equalsIgnoreCase("ACME")) return false;
        if (subType.equals("cargo ship") && !v.get("manufacturer").equalsIgnoreCase("Consolidated Products")) return false;
        if (subType.equals("jetski") && !v.get("color").equalsIgnoreCase("yellow")) return false;

        if (mainType.equals("sailing vessel")) {
            return validateSails(v, subType);
        } else {
            return validateEngine(v, subType);
        }
    }

    private static boolean validateEngine(Map<String, String> v, String subType) {
        String[] engineParts = v.get("engine").split(",");
        if (engineParts.length != 2) return false;
        String fuel = engineParts[1].trim().toLowerCase();
        if (!validFuelTypes.contains(fuel)) return false;

        return switch (subType) {
            case "jetski" -> fuel.equals("petrol");
            case "yacht" -> fuel.equals("petrol") || fuel.equals("diesel");
            case "cargo ship" -> fuel.equals("diesel");
            default -> false;
        };
    }

    private static boolean validateSails(Map<String, String> v, String subType) {
        String[] parts = v.get("sails").split(",");
        if (parts.length != 3) return false;
        String material = parts[1].trim().toLowerCase();
        if (!validSailMaterials.contains(material)) return false;
        String countStr = parts[2].trim();
        if (!countStr.matches("\\d+")) return false;
        int count = Integer.parseInt(countStr);

        return switch (subType) {
            case "frigate" -> count == 10;
            case "schooner" -> count == 6;
            case "xebec" -> count == 3;
            default -> false;
        };
    }
}
