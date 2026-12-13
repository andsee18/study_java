package b02_5_strings_exceptions_io.day02_exceptions;


import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Задача 3. Чтение людей в список объектов
 * <p>
 * Создай класс Person с private-полями name и age, конструктором, геттерами
 * и переопределённым toString().
 * <p>
 * Реализуй статический метод List<Person> parseFileToObjList(File file):
 * - прочитай тот же people.txt через try-with-resources;
 * - для каждой строки создай Person;
 * - вынеси разбор строки в отдельный метод parsePerson(String line);
 * - если файла нет, выведи "Файл не найден";
 * - если есть ошибка формата или возраста, выведи
 * "Некорректный входной файл" и не возвращай частично созданный список.
 * <p>
 * В main():
 * - выведи импортированный список и количество людей;
 * - выведи самого старшего человека;
 * - проверь отсутствие файла и ошибочную строку.
 * <p>
 * Дополнительное усложнение: создай собственное checked-исключение
 * InvalidPersonDataException и используй его в parsePerson().
 */
public class Task03PeopleAsObjects {
    public static void main(String[] args) {
        File file = new File("people.txt" );
        List<Person> finalPeople = parseFileToObjList(file);
        System.out.println(finalPeople + " колво людей = " + finalPeople.size());
        if (!finalPeople.isEmpty()) {
            Person oldest = finalPeople.get(0);
            for (int i = 1; i < finalPeople.size(); i++) {
                if (finalPeople.get(i).getAge() > oldest.getAge()) {
                    oldest = finalPeople.get(i);
                }
            }
            System.out.println("самый старший = " + oldest);
        }
        File file1 = new File("фвфыв.txt" );
        List<Person> finalPeople1 = parseFileToObjList(file1);
        File file2 = new File("people1.txt" );
        List<Person> finalPeople2 = parseFileToObjList(file2);

    }

    public static List<Person> parseFileToObjList(File file) {
        List<Person> peopleInfo = new ArrayList<>();
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String stringPerson = scanner.nextLine();
                Person person = parsePerson(stringPerson);
                peopleInfo.add(person);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Файл не найден" );
            return List.of();
        } catch (IllegalArgumentException e) {
            System.out.println("Некорректный входной файл" );
            return List.of();
        }
        return peopleInfo;
    }

    public static Person parsePerson(String line) {
        String trimmedLine = line.trim();
        if (trimmedLine.isEmpty()) {
            throw new IllegalArgumentException();
        }
        String[] parts = trimmedLine.split("\\s+" );
        if (parts.length != 2 || parts[0].isBlank()) {
            throw new IllegalArgumentException();
        }
        int age = Integer.parseInt(parts[1]);
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException();
        }
        Person person = new Person(parts[0], age);
        return person;
    }
}

class Person {
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String toString() {
        return name + ":" + age;
    }
}
