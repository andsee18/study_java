package b02_5_strings_exceptions_io.day02_exceptions;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

/**
 * Задача 1. Проверка файла с числами
 * <p>
 * Создай numbers.txt и запиши в него целые числа, по одному в строке.
 * <p>
 * Реализуй статический метод printSumDigits(File file):
 * - используй try-with-resources;
 * - если файл не существует, выведи "Файл не найден";
 * - если число не удалось прочитать или чисел не ровно 10, выведи
 * "Некорректный входной файл";
 * - если файл корректный, выведи количество чисел и их сумму.
 * <p>
 * Вызови метод из main().
 * <p>
 * Отдельно проверь корректный файл, файл с неверным количеством чисел
 * и отсутствующий файл.
 */
public class Task01FileNumbers {
    public static void main(String[] args) {
        File file = new File("numbers.txt");
        Task01FileNumbers.printSumDigits(file);
    }

    public static void printSumDigits(File file) {
        try (Scanner scanner = new Scanner(file)) {
            int count = 0;
            int sum = 0;
            while (scanner.hasNextLine()) {
                sum += Integer.parseInt(scanner.nextLine());
                count++;
            }
            if (count != 10) {
                throw new IllegalArgumentException("Некорректный входной файл");
            }
            System.out.println("10 чисел, сумма = " + sum);
        } catch (IllegalArgumentException e) {
            System.out.println("Некорректный входной файл");
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден");
        }

    }
}
