package b03_collections.day01_arraylist.task3;

import java.util.ArrayList;

/**
 * Задача 3. Плейлист
 * <p>
 * Создай класс Song с private-полями title и artist, конструктором, геттерами
 * и toString(). Не допускай null и пустые значения названия и исполнителя.
 * <p>
 * Создай класс Playlist, который хранит песни в ArrayList<Song>. Реализуй:
 * - addSong(Song song);
 * - getSong(int index);
 * - moveSong(int fromIndex, int toIndex);
 * - removeSong(int index);
 * - findSongsByArtist(String artist), возвращающий новый список совпадений;
 * - getSongs(), возвращающий безопасный для чтения обход всех песен.
 * <p>
 * В main():
 * - добавь несколько песен, включая двух одного исполнителя;
 * - выведи плейлист по порядку;
 * - найди песни заданного исполнителя;
 * - перемести песню и проверь новый порядок;
 * - удали песню и проверь поведение для пустого списка и неверного индекса.
 * <p>
 * Сохраняй порядок песен. Не используй массив вместо ArrayList и не меняй
 * внутренний список напрямую из main().
 */
public class Task03Playlist {
    public static void main(String[] args) {
        Playlist playlist = new Playlist();
        Song song1 = new Song("Narcotic", "9mice");
        Song song2 = new Song("Roman", "9mice");
        Song song3 = new Song("Розовое вино 2", "morgen");
        Song song4 = new Song("Rockstar", "3g0th2002");
        Song song5 = new Song("Валентина", "Платина");
        playlist.addSong(song1);
        playlist.addSong(song2);
        playlist.addSong(song3);
        playlist.addSong(song4);
        playlist.addSong(song5);
        System.out.println(playlist.getSongs());
        System.out.println(playlist.findSongsByArtist("9mice"));
        System.out.println(playlist.moveSong(1, 4));
        System.out.println(playlist.getSongs());
        System.out.println(playlist.removeSong(3));
        Playlist playlist1 = new Playlist();
        System.out.println(playlist1.getSongs());
        System.out.println(playlist.removeSong(14));
    }
}
