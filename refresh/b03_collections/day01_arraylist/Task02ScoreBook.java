package b03_collections.day01_arraylist;


import java.util.ArrayList;

/**
 * Задача 2. Журнал результатов
 * <p>
 * Создай ArrayList<Integer> с результатами 8 студентов (баллы от 0 до 100).
 * Напиши методы:
 * - addScore(ArrayList<Integer> scores, int score) — добавляет допустимый балл;
 * - findScore(ArrayList<Integer> scores, int score) — возвращает
 * индекс
 * первого совпадения или -1;
 * - removeScore(ArrayList<Integer> scores, int score) — удаляет первое
 * совпадение и сообщает, получилось ли это;
 * - calculateAverage(ArrayList<Integer> scores) — возвращает среднее
 * арифметическое или явно обрабатывает пустой список.
 * <p>
 * Проверь допустимое и недопустимое добавление, поиск существующего и
 * отсутствующего балла, повторяющиеся баллы и пустой список.
 * <p>
 * Не удаляй элементы из списка внутри for-each. Для удаления по условию
 * используй обычный индексный цикл и учитывай, что после удаления элементы
 * сдвигаются.
 */
public class Task02ScoreBook {
    public static void main(String[] args) {
        ArrayList<Integer> scoreStudents = new ArrayList<>();
        scoreStudents.add(23);
        scoreStudents.add(67);
        scoreStudents.add(12);
        scoreStudents.add(2);
        scoreStudents.add(94);
        scoreStudents.add(59);
        scoreStudents.add(65);
        scoreStudents.add(97);

        addScore(scoreStudents, -2);
        addScore(scoreStudents, 97);

        System.out.println(findScore(scoreStudents, 2));
        System.out.println(findScore(scoreStudents, 11));

        System.out.println(removeScore(scoreStudents, 97));

        System.out.println(calculateAverage(scoreStudents));
        ArrayList<Integer> list = new ArrayList<>();
        System.out.println(calculateAverage(list));


    }

    public static double calculateAverage(ArrayList<Integer> scores) {
        if (scores.isEmpty()) {
            return -1;
        }
        double value = 0;
        for (Integer element : scores) {
            value += element;
        }
        double answer = value / scores.size();
        return answer;

    }

    public static void addScore(ArrayList<Integer> scores, int score) {
        try {
            if (score < 0 || score > 100) {
                throw new IllegalArgumentException();
            }
            scores.add(score);
        } catch (IllegalArgumentException e) {
            System.out.println("Неверные входные данные");
        }
    }

    public static int findScore(ArrayList<Integer> scores, int score) {
        for (int i = 0; i < scores.size(); i++) {
            if (scores.get(i) == score) {
                return i;
            }
        }
        return -1;
    }

    public static boolean removeScore(ArrayList<Integer> scores, int score) {
        for (int i = 0; i < scores.size(); i++) {
            if (scores.get(i) == score) {
                scores.remove(i);
                return true;
            }
        }
        return false;
    }
}
