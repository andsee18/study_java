package b03_collections.day01_arraylist;

import java.util.ArrayList;
import java.util.List;

/**
 * Задача 1. Операции с ArrayList
 * <p>
 * Создай ArrayList<String> с названиями пяти любимых фильмов или игр.
 * <p>
 * В main():
 * - выведи размер списка;
 * - выведи первый и последний элементы;
 * - замени один элемент через set();
 * - вставь новый элемент в середину списка;
 * - удали один элемент по индексу и один по значению;
 * - выведи итоговый список через обычный for и for-each.
 * <p>
 * Проверь отдельно пустой список и попытку обратиться к индексу за его
 * границами. Объясни, почему после вставки или удаления индексы элементов
 * меняются.
 */
public class Task01ArrayListBasics {
    public static void main(String[] args) {
        List<String> favoriteGames = new ArrayList<>();
        favoriteGames.add("cs go");
        favoriteGames.add("dota 2");
        favoriteGames.add("far cry 5");
        favoriteGames.add("mafia 2");
        favoriteGames.add("gta 6");
        System.out.println(favoriteGames.size());
        System.out.println(favoriteGames.getFirst());
        System.out.println(favoriteGames.getLast());
        favoriteGames.set(2, "far cry 3");
        favoriteGames.add(favoriteGames.size() / 2, "gta 5");
        favoriteGames.remove(1);
        favoriteGames.remove("gta 6");

        for (int i=0;i<favoriteGames.size();i++){
            System.out.println(favoriteGames.get(i));
        }
        System.out.println(" ");
        for(String element: favoriteGames){
            System.out.println(element);
        }
        System.out.println(" ");
        System.out.println(favoriteGames);

        List<String> list = new ArrayList<>();
        System.out.println(list.get(12));
    }
}
