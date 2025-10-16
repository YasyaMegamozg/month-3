package calculator;
import java.io.*;
import java.net.Socket;
import java.net.UnknownHostException;
import java.util.Scanner;

public class MainApp {
    public static void main(String[] args){
        System.out.println("Подключаюсь к серверу...");
        try(Socket socket = new Socket("localhost", 8810)) {
            System.out.println("Соединение установлено!");

            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter out = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            Scanner scanner = new Scanner(System.in);

            String existOperatons = in.readLine();
            System.out.println(existOperatons);

            System.out.print("Введите первое число: ");
            double a = scanner.nextDouble();

            System.out.print("Введите второе число: ");
            double b = scanner.nextDouble();

            System.out.print("Введите операцию (+, -, *, /): ");
            String operation = scanner.next();

            String request = a + " " + operation + " " + b;
            out.write(request + "\n");
            out.flush();

            String response = in.readLine();
            System.out.println("Ответ сервера: " + response);

        } catch (UnknownHostException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } ;

    }

}
