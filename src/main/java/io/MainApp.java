package io;

public class MainApp {
    public static void main(String[] args) {
        FileManager fm = new FileManager();
        UserInterface ui = new UserInterface();
        String[] files = {"doc1", "doc2"};

        ui.showFiles(files);

        int choice = ui.askFileNumber(files);
        String filename = files[choice - 1];

        fm.readFile(filename);

        ui.askForText();

        fm.appendToFile(filename, ui.getLastInput());

        fm.readFile(filename);

        ui.close();

    }
}
