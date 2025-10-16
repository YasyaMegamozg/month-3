package calculator;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class PingServer {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(8810);
        System.out.println("Сервер запущен. Жду подключения...");
        while(true){
            Socket socket = serverSocket.accept();
            System.out.println("Подключение клиента");
            readRequest(socket);
        }
    }

    private static void readRequest(Socket socket) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

        writer.write("Доступные операции: + - * /\n");
        writer.flush();

        String request = reader.readLine();
        System.out.println("Получено от клиента: " + request);
        if (request == null || request.isEmpty()) {
            socket.close();
            return;
        }

        try {
            String[] parts = request.split(" ");
            double a = Double.parseDouble(parts[0]);
            String operation = parts[1];
            double b = Double.parseDouble(parts[2]);
            double result = CalculatorWork.compute(a, b, operation);

            writer.write("Результат: " + result + "\n");
        } catch (Exception e) {
            writer.write("Ошибка: " + e.getMessage() + "\n");
        }

        writer.flush();
        socket.close();
        System.out.println("Ответ отправлен клиенту.\n");


    }
}
