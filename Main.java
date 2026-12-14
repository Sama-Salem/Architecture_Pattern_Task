public class Main {

    public static void main(String[] args) {

        RestaurantService restaurant =
                new RestaurantService();

        OrdersService orders =
                new OrdersService(restaurant);

        System.out.println(
                orders.order("Shaimaa", "pizza")
        );

        System.out.println(
                orders.order("Shaimaa", "burger")
        );

        System.out.println(
                orders.order("Shaimaa", "pasta")
        );
    }
}