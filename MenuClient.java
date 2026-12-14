import java.net.*;
import java.io.*;

public class MenuClient {

    public double getPrice(String item) throws Exception {

        Socket socket = new Socket("localhost", 5001);

        PrintWriter output = new PrintWriter(
            socket.getOutputStream(), true
        );

        BufferedReader input = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );

        output.println(item);

        String response = input.readLine();

        socket.close();

        if (response.equals("NOT_FOUND")) {
            return -1;
        }

        return Double.parseDouble(response);
    }
}