import java.net.*;
import java.io.*;
import java.util.*;

public class MenuService {

    private static Map<String, Double> menuPrices =
        new HashMap<>();

    public static void main(String[] args) throws Exception {

        menuPrices.put("pizza", 120.0);
        menuPrices.put("burger", 90.0);

        ServerSocket server = new ServerSocket(5001);

        System.out.println("Menu Service Started");

        while (true) {

            Socket socket = server.accept();

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true
            );

            String item = input.readLine();

            if (menuPrices.containsKey(item)) {
                output.println(menuPrices.get(item));
            } else {
                output.println("NOT_FOUND");
            }

            socket.close();
        }
    }
}