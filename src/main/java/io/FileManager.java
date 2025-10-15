package io;

import java.io.*;

public class FileManager {

    public void readFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            System.out.println("\nСодержимое файла : " + filename);
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла: " + e.getMessage());
        }
    }

    public void appendToFile(String filename, String text) {
        try (FileWriter writer = new FileWriter(filename, true)) {
            writer.write(text + System.lineSeparator());
            System.out.println(" Строка  записана в " + filename);
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла: " + e.getMessage());
        }
    }
}
