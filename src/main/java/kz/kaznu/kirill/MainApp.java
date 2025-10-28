package kz.kaznu.kirill;

import java.io.*;

import java.nio.file.*;

import java.util.List;

import java.util.Scanner;

public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String projectDir = System.getProperty("user.dir");
        File folder = new File(projectDir);

        System.out.println("Текстовые файлы: ");
        File[] txtFiles = folder.listFiles((dir, name) -> name.endsWith(".txt"));

        if (txtFiles == null || txtFiles.length == 0) {
            System.out.println("Нет файлов!");
            return;
        }

        for (File file : txtFiles) {
            System.out.println(" - " + file.getName());
        }

        System.out.print("\nВведите имя файла: ");
        String fileName = scanner.nextLine();
        Path filePath = Paths.get(projectDir, fileName);

        if (!Files.exists(filePath)) {
            System.out.println("Файла нет, нужно создать.");
            try {
                Files.createFile(filePath);
            } catch (IOException e) {
                System.out.println("Ошибка: " + e.getMessage());
                return;
            }
        }

        System.out.println("\nВ файле '" + fileName + "' находится: ");
        try {
            List<String> lines = Files.readAllLines(filePath);
            if (lines.isEmpty()) {
                System.out.println("(файл пуст)");
            } else {
                for (String line : lines) {
                    System.out.println(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }

        System.out.println("\nТеперь можно вводить текст, при вводе пустой строки работа заканчивается.");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath.toFile(), true))) {
            while (true) {
                System.out.print("> ");
                String input = scanner.nextLine();
                if (input.isEmpty()) break;
                writer.write(input);
                writer.newLine();
                writer.flush();
            }
        } catch (IOException e) {
            System.out.println("Ошибка записи файла: " + e.getMessage());
        }

        System.out.println("\nРабота самодельного текстового редактора завершена, Изменения сохранены в файл '" + fileName + "'.");
    }
}
