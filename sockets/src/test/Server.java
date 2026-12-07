package test;

import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.OutputStreamWriter;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    public static long gcd(long a, long b) {
        a = Math.abs(a);
        b = Math.abs(b);

        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    public static void main(String[] args) {
        try {
            ServerSocket ss = new ServerSocket(9001);

            System.out.println("Waiting...");

            Socket so = ss.accept();

            System.out.println("Client connected");

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(so.getInputStream()));

            BufferedWriter out = new BufferedWriter(
                    new OutputStreamWriter(so.getOutputStream()));

            // Получение запроса
            String message = in.readLine();

            System.out.println("Request: " + message);

            // Разделение строки на два числа
            String[] parts = message.split(" ");

            long a = Long.parseLong(parts[0]);
            long b = Long.parseLong(parts[1]);

            // Вычисление результата
            long result = gcd(a, b);

            // Отправка результата клиенту
            out.write(String.valueOf(result));
            out.newLine();
            out.flush();

            System.out.println("Result: " + result);

            so.close();
            ss.close();

            System.out.println("End...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}