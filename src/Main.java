
public class Main {

    public static void main(String[] args) {

        // 1. Create artists
        Artist artist1 = new Artist("Bruno Mars", "pop-soul", 2004);
        Artist artist2 = new Artist("The Weeknd", "R&B", 2010);

        // 2. Create songs
        Song s1 = new Song("Nurasyl", artist1, 185);
        Song s2 = new Song("Die with A Smile", artist1, 255);
        Song s3 = new Song("Timeless", artist2, 255);
        Song s4 = new Song("Starboy", artist2, 230);

        // 3. Invalid objects
        Artist invalidArtist = new Artist("", null, 1800);
        Song invalidSong = new Song("", null, -10);

        System.out.println("=== INVALID OBJECTS ===");
        System.out.println(invalidArtist);
        System.out.println(invalidSong);

        // 4. Create playlists
        Playlist playlist1 = new Playlist("My Playlist", 5);
        Playlist playlist2 = new Playlist("Favorite Songs", 5);

        // 5. Add songs
        playlist1.add(s1);
        playlist1.add(s2);
        playlist1.add(s3);

        playlist2.add(s1);
        playlist2.add(s4);

        // 6. Play all songs 3 times
        playlist1.playAll();
        playlist1.playAll();
        playlist1.playAll();

        playlist2.playAll();
        playlist2.playAll();
        playlist2.playAll();

        // 7. Add likes
        s1.like();
        s1.like();
        s2.like();

        // 8. Print reports
        System.out.println("\n=== PLAYLIST 1 ===");
        playlist1.printReport();

        System.out.println("\n=== PLAYLIST 2 ===");
        playlist2.printReport();

        // 9. Shared song proof
        System.out.println("\n=== SHARED SONG TEST ===");
        System.out.println("Plays in playlist 1: "
                + playlist1.get(0).getPlays());

        System.out.println("Plays in playlist 2: "
                + playlist2.get(0).getPlays());

        // 10. Most played
        System.out.println("\n=== MOST PLAYED ===");
        System.out.println(playlist1.mostPlayed());

        // 11. Move up
        System.out.println("\n=== MOVE UP ===");
        playlist1.moveUp(2);
        playlist1.printReport();

        // 12. Remove
        System.out.println("\n=== REMOVE ===");
        System.out.println("Removed: " + playlist1.remove(1));
        playlist1.printReport();

        // 13. Copy test
        System.out.println("\n=== COPY TEST ===");

        Song[] copy = playlist1.getSongs();

        copy[0] = null;

        System.out.println("Original: " + playlist1.get(0));
        System.out.println("Copy: " + copy[0]);
    }
}
