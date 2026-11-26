import java.util.*;

// Uma música da playlist, já pronta
class Song {
    private final String artist;
    private final String title;

    public Song(String artist, String title) {
        this.artist = artist;
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return title + " (" + artist + ")";
    }
}

class Playlist {
    // A playlist guarda as músicas nesta lista, da próxima a tocar até a última
    private final LinkedList<Song> songs = new LinkedList<>();

    // Coloca a música no fim da playlist
    public void addLast(Song song) {
    }

    // Coloca a música no começo, para tocar logo a seguir
    public void addNext(Song song) {
    }

    // Coloca a música na posição indicada, contando a partir de 1
    public void insert(int position, Song song) {
    }

    // Tira a primeira música com esse título e a devolve, ou devolve null se não houver
    public Song remove(String title) {
        return null;
    }

    // Tira todas as músicas desse artista e devolve quantas saíram
    public int removeArtist(String artist) {
        return 0;
    }

    // Tira a primeira música e a devolve, ou devolve null se a playlist estiver vazia
    public Song play() {
        return null;
    }

    // Devolve as músicas separadas por vírgula e espaço, ou (empty) se não houver nenhuma
    public String show() {
        return "";
    }
}

// O main já está pronto, não altere
public class Solution01 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = Integer.parseInt(scanner.nextLine());
        Playlist playlist = new Playlist();

        for (int i = 0; i < n; i++) {
            String[] parts = scanner.nextLine().split(" ");
            switch (parts[0]) {
                case "ADD":
                    playlist.addLast(new Song(parts[1], parts[2]));
                    break;
                case "NEXT":
                    playlist.addNext(new Song(parts[1], parts[2]));
                    break;
                case "INSERT":
                    try {
                        playlist.insert(Integer.parseInt(parts[1]), new Song(parts[2], parts[3]));
                    } catch (IndexOutOfBoundsException e) {
                        System.out.println("error: invalid position " + parts[1]);
                    }
                    break;
                case "REMOVE":
                    Song removed = playlist.remove(parts[1]);
                    System.out.println(removed == null ? "error: not found: " + parts[1] : "removed: " + removed);
                    break;
                case "REMOVE_ARTIST":
                    System.out.println("removed " + playlist.removeArtist(parts[1]) + " songs by " + parts[1]);
                    break;
                case "PLAY":
                    Song song = playlist.play();
                    System.out.println(song == null ? "error: empty playlist" : "playing: " + song);
                    break;
                case "SHOW":
                    System.out.println("playlist: " + playlist.show());
                    break;
            }
        }
        scanner.close();
    }
}
