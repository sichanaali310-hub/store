package Shop.Inventory.Store.Inventory.Services;

public class UnitParser {
    public static int parseQuantity(String unitString) {
        if (unitString == null || unitString.isEmpty()) return 0;
        String[] parts = unitString.split(" ");
        try {
            return Integer.parseInt(parts[0]);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    public static String parseUnitType(String unitString) {
        if (unitString == null || unitString.isEmpty()) return "";
        String[] parts = unitString.split(" ");
        return parts.length > 1 ? parts[1] : "";
    }
}
