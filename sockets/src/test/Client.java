package test;

import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.OutputStreamWriter;
import java.io.InputStreamReader;
import java.net.Socket;

public class Client {

    public static void main(String[] args) {
        try {
            Socket so = new Socket("localhost", 9001);

            BufferedWriter out = new BufferedWriter(
                    new OutputStreamWriter(so.getOutputStream()));

            BufferedReader in = new BufferedReader(
                    new InputStreamReader(so.getInputStream()));

            // Формирование запроса
            String message = "48 36";

            // Отправка запроса
            out.write(message);
            out.newLine();
            out.flush();

            System.out.println("Request: " + message);

            // Получение ответа от сервера
            String response = in.readLine();

            System.out.println("Result: " + response);

            // Закрытие соединения
            so.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}