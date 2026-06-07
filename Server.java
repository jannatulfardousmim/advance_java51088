import java.io.*;
import java.net.*;
import java.util.*;

public class Server {

    public static void main(String[] args) {

        try {
            ServerSocket serverSocket = new ServerSocket(5000);

            System.out.println("Server started...");
            System.out.println("Waiting for client...");

            Socket socket = serverSocket.accept();
            System.out.println("Client connected!");

            DataInputStream dis =
                    new DataInputStream(socket.getInputStream());

            String[] names = new String[100];
            HashMap<Integer, Integer[]> map = new HashMap<>();

            int count = 0;

            while (true) {

                int id = dis.readInt();
                if (id == -1) break;

                String name = dis.readUTF();
                int m1 = dis.readInt();
                int m2 = dis.readInt();
                int m3 = dis.readInt();

                names[count++] = name;
                map.put(id, new Integer[]{m1, m2, m3});
            }

            System.out.println("\n--- STUDENT DATA ---");

            for (Map.Entry<Integer, Integer[]> e : map.entrySet()) {
                System.out.println(
                        "ID: " + e.getKey() +
                        " Marks: " + Arrays.toString(e.getValue())
                );
            }

            System.out.println("\nNames:");
            for (int i = 0; i < count; i++) {
                System.out.println(names[i]);
            }

            dis.close();
            socket.close();
            serverSocket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}