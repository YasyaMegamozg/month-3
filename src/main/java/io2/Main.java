package io2;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Введите имя файла: ");
        String filename = sc.nextLine().trim();

        System.out.print("Введите искомую последовательность: ");
        String sequence = sc.nextLine();

        int count = 0;
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(filename), StandardCharsets.UTF_8))) {

            String line;
            while ((line = reader.readLine()) != null) {
                count += countOccurrences(line, sequence);
            }
            System.out.println("Вхождений найдено: " + count);
        } catch (IOException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static int countOccurrences(String text, String sequence) {
        int count = 0, index = 0;
        while ((index = text.indexOf(sequence, index)) != -1) {
            count++;
            index += sequence.length();
        }
        return count;
    }
}
