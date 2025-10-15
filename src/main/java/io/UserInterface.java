package io;

import java.util.Scanner;

public class UserInterface {
    private final Scanner scanner = new Scanner(System.in);
    private String lastInput;

    public void showFiles(String[] files) {
        System.out.println("Доступные файлы : " + files.length);
        for (int i = 0; i < files.length; i++) {
            System.out.println((i + 1) + ". " + files[i]);
        }
    }

    public int askFileNumber(String[] files) {
        System.out.println("\nВведите номер файла, с которым хотите работать : ");
        int choice = scanner.nextInt();
        scanner.nextLine();
        String filename = files[choice - 1];
        System.out.println("Вы выбрали: " + filename);
        return choice;
    }

    public void askForText() {
        System.out.print("\nВведите текст: ");
        lastInput = scanner.nextLine();
    }
    public String getLastInput() {
        return lastInput;
    }

    public void close() {
        scanner.close();
    }
}
