package pr6.files;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class FileTasks {
    public static void write(String path, String text, boolean append) throws IOException {
        try (FileWriter writer = new FileWriter(path, StandardCharsets.UTF_8, append)) {
            writer.write(text);
        }
    }
    public static String read(String path) throws IOException {
        StringBuilder text = new StringBuilder();
        try (FileReader reader = new FileReader(path, StandardCharsets.UTF_8)) {
            int character;
            while ((character = reader.read()) != -1) text.append((char) character);
        }
        return text.toString();
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        System.out.println("Путь к файлу:");
        String path = scanner.nextLine();
        System.out.println("1 — запись, 2 — чтение, 3 — замена, 4 — добавление:");
        String choice = scanner.nextLine();
        try {
            switch (choice) {
                case "1", "3", "4" -> {
                    System.out.println("Введите текст (одна строка):");
                    String text = scanner.nextLine();
                    write(path, text, choice.equals("4"));
                    System.out.println("Готово.");
                }
                case "2" -> System.out.println(read(path));
                default -> System.out.println("Неизвестный пункт меню.");
            }
        } catch (IOException e) {
            System.err.println("Ошибка работы с файлом: " + e.getMessage());
        }
    }
}
