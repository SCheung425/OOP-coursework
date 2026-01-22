import java.util.*;

public class EVEMain {
    public static void main(String[] args) {
        try {
            List<Map<String, String>> vehicles = InputParser.parse(System.in);

            vehicles.sort(Comparator.comparingInt(v -> Integer.parseInt(v.get("vehicle_id").replaceFirst("^0+(?!$)", ""))));

            for (Map<String, String> vehicle : vehicles) {
                String id = vehicle.get("vehicle_id").replaceFirst("^0+(?!$)", "");
                vehicle.remove("vehicle_id");

                boolean valid = false;
                int cost = 0;

                if (vehicle.containsKey("type")) {
                    String[] typeParts = vehicle.get("type").split(",");
                    if (typeParts.length == 2) {
                        String mainType = typeParts[0].trim();
                        switch (mainType) {
                            case "car":
                            case "truck":
                            case "motorcycle":
                                valid = CarValidator.isValid(vehicle);
                                cost = CarCostCalculator.calculate(vehicle);
                                break;
                            case "sailing vessel":
                            case "powered vessel":
                                valid = SeaVehicleValidator.isValid(vehicle);
                                cost = SeaCostCalculator.calculate(vehicle);
                                break;
                        }
                    }
                }

                vehicle.put("valid", String.valueOf(valid));
                vehicle.put("cost", String.valueOf(cost));

                List<String> keys = new ArrayList<>(vehicle.keySet());
                keys.remove("vehicle_id");
                Collections.sort(keys);

                System.out.println("vehicle_id: " + id);
                for (String key : keys) {
                    System.out.println(key + ": " + cleanValue(vehicle.get(key)));
                }
                System.out.println();
            }
        } catch (Exception e) {
            System.out.println("Something went wrong: " + e.getMessage());
        }
    }

    private static String cleanValue(String value) {
        String[] parts = value.split(",");
        List<String> cleaned = new ArrayList<>();
        for (String part : parts) {
            part = part.trim();
            if (part.matches("\\d+")) {
                part = part.replaceFirst("^0+(?!$)", "");
            }
            cleaned.add(part);
        }
        return String.join(", ", cleaned);
    }
}

