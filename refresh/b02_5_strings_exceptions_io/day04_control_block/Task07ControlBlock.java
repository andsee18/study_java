package b02_5_strings_exceptions_io.day04_control_block;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

/**
 * Контрольная задача. Новые темы не смотреть.
 * <p>
 * В папке проекта должен быть employees.txt следующего формата:
 * 1 Mike 24
 * 2 Anna 31
 * 3 John 19
 * <p>
 * Реализовать:
 * 1. Identifiable с методом int getId().
 * 2. Employee с полями id, name, age; конструктор, геттеры и toString().
 * 3. Repository<T extends Identifiable> со списком объектов:
 * add(T item), findById(int id), removeById(int id).
 * 4. parseEmployees(File file), который читает файл через try-with-resources,
 * проверяет формат строки, возраст и уникальность id и возвращает Repository<Employee>.
 * 5. formatReport(Repository<Employee> repository), который собирает строку отчета через StringBuilder.
 * <p>Некорректный входной файл
 * Отдельно проверить:
 * - отсутствующий файл;
 * - пустую строку;
 * - строку с неверным форматом;
 * - отрицательный возраст;
 * - возраст больше 120;
 * - нечисловой возраст;
 * - дубликат id;
 * - поиск существующего и отсутствующего id;
 * - удаление существующего и отсутствующего id;
 * - корректный отчет через StringBuilder.
 * <p>
 * Для некорректных данных выводить:
 * - "Файл не найден";
 * - "Некорректный входной файл".
 * Не возвращать частично заполненное хранилище при ошибке.
 */
public class Task07ControlBlock {
    public static void main(String[] args) {
        File file = new File("employees.txt");
        Repository<Employee> repository = parseEmployees(file);
        System.out.println(formatReport(repository));
        System.out.println(repository.findById(2));
        System.out.println(repository.findById(22));
        repository.removeById(1);
        repository.removeById(11);
        System.out.println("Проверка неверный файл: ");
        File file1 = new File("employees_invalid.txt");
        Repository<Employee> repository1 = parseEmployees(file1);
    }

    public static String formatReport(Repository<Employee> repository) {
        StringBuilder sb = new StringBuilder();

        sb.append("Сотрудники: ").append(System.lineSeparator());
        Iterator<Employee> iterator = repository.getAll().iterator();
        if (!iterator.hasNext()) {
            return "Пустой файл";
        }
        while (iterator.hasNext()) {
            Employee element = iterator.next();
            sb.append(element).append(System.lineSeparator());
        }
        return sb.toString();
    }

    public static Repository<Employee> parseEmployees(File file) {
        Repository<Employee> object = new Repository<>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String trimmed = scanner.nextLine().trim();
                String[] humanInfo = trimmed.split("\\s+");
                if (humanInfo.length != 3) {
                    throw new IllegalArgumentException();
                }
                int age = Integer.parseInt(humanInfo[2]);
                if (age < 0 || age > 120) {
                    throw new IllegalArgumentException();
                }
                if (humanInfo[1].isEmpty()) {
                    throw new IllegalArgumentException();
                }
                String name = humanInfo[1];
                int id = Integer.parseInt(humanInfo[0]);
                if (object.findById(id) != null) {
                    throw new IllegalArgumentException();
                }
                Employee employee = new Employee(id, name, age);
                object.add(employee);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден");
        } catch (IllegalArgumentException e) {
            System.out.println("Некорректный входной файл");
            return new Repository<>();
        }

        return object;
    }
}
