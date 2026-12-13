package b02_5_strings_exceptions_io.day02_exceptions;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Задача 2. Чтение людей в список строк
 * <p>
 * Создай people.txt со строками вида:
 * Mike 24
 * John 19
 * Anna 20
 * Miguel 5
 * <p>
 * Реализуй статический метод List<String> parseFileToStringList(File file):
 * - используй try-with-resources;
 * - каждая корректная строка должна попасть в список без изменения;
 * - строка должна содержать имя и возраст;
 * - имя не может быть пустым, возраст должен быть целым числом от 0 до 120;
 * - если файла нет, выведи "Файл не найден";
 * - если есть хотя бы одна некорректная строка, выведи
 * "Некорректный входной файл" и не возвращай частично заполненный список.
 * <p>
 * В main() выведи количество найденных людей и сам список.
 */
public class Task02PeopleAsStrings {
    public static void main(String[] args) {
        File file = new File("people.txt");
        List<String> people = parseFileToStringList(file);
        System.out.println("Количество людей: " + people.size());
        System.out.println(people);
    }

    public static List<String> parseFileToStringList(File file) {
        List<String> peopleInfo = new ArrayList<>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String person = scanner.nextLine();
                validatePersonLine(person);
                peopleInfo.add(person);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден");
            return List.of();
        } catch (IllegalArgumentException e) {
            System.out.println("Некорректный входной файл");
            return List.of();
        }
        return peopleInfo;
    }

    private static void validatePersonLine(String line) {
        String trimmedLine = line.trim();
        if (trimmedLine.isEmpty()) {
            throw new IllegalArgumentException();
        }

        String[] parts = trimmedLine.split("\\s+");
        if (parts.length != 2 || parts[0].isBlank()) {
            throw new IllegalArgumentException();
        }

        int age = Integer.parseInt(parts[1]);
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException();
        }
    }
}
