import java.util.ArrayList;
import java.util.List;

public class OrdersService {

    private RestaurantService restaurant;
    private List<String> orders = new ArrayList<>();

    public OrdersService(RestaurantService restaurant) {
        this.restaurant = restaurant;
    }

    public String order(String customer, String item) {

        Double price = restaurant.getPrice(item);

        if (price == null) {
            return "Error: not on the menu";
        }

        orders.add(customer + ":" + item);

        return "Order for " + item + " costs " + price + " EGP";
    }
}