package b03_collections.day01_arraylist.task3;

public class Song {

    private String title;
    private String artist;

    public Song(String title, String artist) {
        setTitle(title);
        setArtist(artist);
    }

    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        if (artist == null || artist.isBlank()) {
            throw new IllegalArgumentException("Исполнитель не может быть пустым");
        }
        this.artist = artist;
    }

    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Название не может быть пустым");
        }
        this.title = title;
    }

    @Override
    public String toString() {
        return artist + " : " + title;
    }
}
