package calculator;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        System.out.println("Подключаюсь к серверу...");

        try (Socket socket = new Socket("localhost", 8810);
             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Соединение установлено!");
            System.out.println(in.readLine());

            // Ввод данных пользователем
            System.out.print("Введите первое число: ");
            double a = scanner.nextDouble();

            System.out.print("Введите второе число: ");
            double b = scanner.nextDouble();

            System.out.print("Введите операцию (+, -, *, /): ");
            String operation = scanner.next();

            // Отправляем запрос серверу
            String request = a + " " + operation + " " + b;
            out.write(request + "\n");
            out.flush();

            // Получаем ответ от сервера
            String response = in.readLine();
            System.out.println(response);

        } catch (IOException e) {
            System.err.println("Ошибка клиента: " + e.getMessage());
        }
    }
}
