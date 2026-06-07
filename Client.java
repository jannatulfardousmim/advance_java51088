import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {

    public static void main(String[] args) {

        try {
            Socket socket = new Socket("localhost", 5000);

            DataOutputStream dos =
                    new DataOutputStream(socket.getOutputStream());

            Scanner sc = new Scanner(System.in);

            System.out.print("How many students? ");
            int n = sc.nextInt();

            for (int i = 0; i < n; i++) {

                System.out.println("\nStudent " + (i + 1));

                System.out.print("ID: ");
                int id = sc.nextInt();

                System.out.print("Name: ");
                String name = sc.next();

                System.out.print("Marks1: ");
                int m1 = sc.nextInt();

                System.out.print("Marks2: ");
                int m2 = sc.nextInt();

                System.out.print("Marks3: ");
                int m3 = sc.nextInt();

                dos.writeInt(id);
                dos.writeUTF(name);
                dos.writeInt(m1);
                dos.writeInt(m2);
                dos.writeInt(m3);
            }

            dos.writeInt(-1);

            System.out.println("Data Sent Successfully!");

            dos.close();
            socket.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}