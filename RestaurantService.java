import java.util.HashMap;
import java.util.Map;

public class RestaurantService {

    private Map<String, Double> menuPrices =
            new HashMap<>();

    public RestaurantService() {
        menuPrices.put("pizza", 120.0);
        menuPrices.put("burger", 90.0);
    }

    public Double getPrice(String item) {
        return menuPrices.get(item);
    }
}