import java.net.*;
import java.io.*;

public class CustomerClient {

    public static void main(String[] args) throws Exception {

        Socket socket = new Socket("localhost", 5002);

        PrintWriter output = new PrintWriter(
            socket.getOutputStream(), true
        );

        BufferedReader input = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );

        output.println("Ali");
        output.println("pizza");

        System.out.println(input.readLine());

        socket.close();
    }
}