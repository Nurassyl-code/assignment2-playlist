
public class LabTests {

    static int passed = 0;
    static int failed = 0;

    public static void check(String testName, boolean result) {

        if (result) {
            System.out.println("PASS: " + testName);
            passed++;
        } else {
            System.out.println("FAIL: " + testName);
            failed++;
        }
    }

    public static void main(String[] args) {

        Artist artist = new Artist("Bruno Mars", "pop-soul", 2004);

        // NORMAL TESTS

        // 1. Artist name
        check("1. Artist name",
                artist.getName().equals("Bruno Mars"));

        Song song = new Song("Die with A Smile", artist, 255);

        // 2. Song duration
        check("2. Song duration",
                song.duration().equals("4:15"));

        song.play();
        song.like();

        // 3. Song like
        check("3. Song like",
                song.getLikes() == 1);

        // BOUNDARY TESTS

        Artist boundaryArtist =
                new Artist("Bruno Mars", "pop-soul", 1900);

        // 4. Minimum debut year
        check("4. Minimum debut year",
                boundaryArtist.getDebutYear() == 1900);

        Artist maximumArtist =
                new Artist("Bruno Mars", "pop-soul", 2026);

        // 5. Maximum debut year
        check("5. Maximum debut year",
                maximumArtist.getDebutYear() == 2026);

        Song boundarySong =
                new Song("Die with A Smile", artist, 3600);

        // 6. Maximum song duration
        check("6. Maximum song duration",
                boundarySong.getSeconds() == 3600);

        // INVALID TESTS

        Artist invalidArtist =
                new Artist("", null, 1800);

        // 7. Invalid artist
        check("7. Invalid artist",
                invalidArtist.getName().equals("Unknown artist")
                        && invalidArtist.getGenre().equals("other")
                        && invalidArtist.getDebutYear() == 0);

        Song invalidSong =
                new Song("", null, -10);

        // 8. Invalid song
        check("8. Invalid song",
                invalidSong.getTitle().equals("Untitled")
                        && invalidSong.getSeconds() == 0);

        Song noPlaySong =
                new Song("Die with A Smile", artist, 255);

        // 9. Like without play
        check("9. Like without play",
                !noPlaySong.like());

        // COPY TEST

        Playlist playlist = new Playlist("Test", 5);

        playlist.add(song);

        Song[] copy = playlist.getSongs();

        copy[0] = null;

        // 10. getSongs returns a copy
        check("10. getSongs returns a copy",
                playlist.get(0) != null);

        // RESULTS

        System.out.println("\n========== RESULTS ==========");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
        System.out.println("Total: " + (passed + failed));
    }
}
