import java.net.*;
import java.io.*;
import java.util.*;

public class OrderService {

    private static List<String> orders = new ArrayList<>();

    private static MenuClient menuClient = new MenuClient();

    public static void main(String[] args) throws Exception {

        ServerSocket server = new ServerSocket(5002);

        System.out.println("Order Service Started");

        while (true) {

            Socket socket = server.accept();

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true
            );

            String customer = input.readLine();
            String item = input.readLine();

            try {

                double price = menuClient.getPrice(item);

                if (price == -1) {

                    output.println("Error: not on the menu");

                } else {

                    orders.add(customer + ":" + item);

                    output.println(
                        "Order for " + item +
                        " costs " + price + " EGP"
                    );
                }

            } catch (Exception e) {

                output.println("Error: Menu Service unavailable");
            }

            socket.close();
        }
    }
}