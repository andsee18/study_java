package b03_collections.day01_arraylist.task3;

import java.util.ArrayList;
import java.util.List;

public class Playlist {
    List<Song> playlist = new ArrayList<>();

    public void addSong(Song song) {
        playlist.add(song);
    }

    public Song getSong(int index) {
        if (index < 0 || index >= playlist.size()) {
            return null;
        }
        return playlist.get(index);
    }

    public boolean moveSong(int fromIndex, int toIndex) {
        if (fromIndex < 0 || fromIndex >= playlist.size()
                || toIndex < 0 || toIndex >= playlist.size()) {
            return false;
        }
        Song song = playlist.get(fromIndex);
        playlist.remove(fromIndex);
        playlist.add(toIndex, song);
        return true;
    }

    public boolean removeSong(int index) {
        if (index < 0 || index >= playlist.size()) {
            return false;
        }
        playlist.remove(index);
        return true;
    }

    public List<Song> findSongsByArtist(String artist) {
        List<Song> songs = new ArrayList<>();
        for (Song song : playlist) {
            if (song.getArtist().equals(artist)) {
                songs.add(song);
            }
        }
        return songs;
    }

    public List<Song> getSongs() {
        return List.copyOf(playlist);
    }
}
