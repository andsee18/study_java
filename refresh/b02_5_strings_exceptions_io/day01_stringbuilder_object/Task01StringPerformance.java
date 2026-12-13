package b02_5_strings_exceptions_io.day01_stringbuilder_object;

/**
 * Задача 1. Сравнение сборки строк
 * <p>
 * Создай одну строку с числами от 0 до 20_000, разделенными пробелами.
 * Реализуй два варианта:
 * - через обычную конкатенацию String;
 * - через StringBuilder.
 * <p>
 * Для каждого варианта:
 * - замерь время через System.currentTimeMillis();
 * - выведи длительность;
 * - выведи получившуюся строку.
 * <p>
 * Не смешивай результаты двух вариантов в одной переменной.
 */
public class Task01StringPerformance {
    public static void main(String[] args) {
        String numbers = "";
        long startTime1 = System.currentTimeMillis();
        for (int i = 0; i <= 20000; i++) {
            numbers = numbers + i+" ";
        }
        long endTime1 = System.currentTimeMillis();
        long elapsedTime1 = endTime1 - startTime1;
        StringBuilder sb = new StringBuilder();
        long startTime2 = System.currentTimeMillis();
        for (int i = 0; i <= 20000; i++) {
            sb.append(i).append(" ");
        }
        long endTime2 = System.currentTimeMillis();
        long elapsedTime2 = endTime2 - startTime2;
        System.out.print(numbers);
        System.out.println(elapsedTime1);
        System.out.println(sb.toString());
        System.out.println(elapsedTime2);
    }

}
