package calculator;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class PingServer {
    public static void main(String[] args) {
        System.out.println("Сервер запущен на порту " + 8810);

        try (ServerSocket serverSocket = new ServerSocket(8810);
             Socket socket = serverSocket.accept()) {

            System.out.println("Клиент подключился!");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

            // Отправляем список операций клиенту
            out.write("Доступные операции: + - * /\n");
            out.flush();

            // Читаем запрос от клиента
            String request = in.readLine();
            if (request == null || request.isEmpty()) return;

            System.out.println("Получен запрос: " + request);

            try {
                // Парсим строку: "число операция число"
                String[] parts = request.split(" ");
                double a = Double.parseDouble(parts[0]);
                String operation = parts[1];
                double b = Double.parseDouble(parts[2]);

                // Выполняем вычисление через switch
                double result;
                switch (operation) {
                    case "+":
                        result = a + b;
                        break;
                    case "-":
                        result = a - b;
                        break;
                    case "*":
                        result = a * b;
                        break;
                    case "/":
                        if (b == 0) throw new ArithmeticException("Деление на ноль!");
                        result = a / b;
                        break;
                    default:
                        throw new IllegalArgumentException("Неизвестная операция: " + operation);
                }

                // Отправляем результат клиенту
                out.write("Результат: " + result + "\n");
                out.flush();
                System.out.println("Ответ отправлен клиенту.");

            } catch (Exception e) {
                // Если ошибка — отправляем её клиенту
                out.write("Ошибка: " + e.getMessage() + "\n");
                out.flush();
                System.err.println("Ошибка при вычислении: " + e.getMessage());
            }

        } catch (IOException e) {
            System.err.println("Ошибка сервера: " + e.getMessage());
        }
    }
}
