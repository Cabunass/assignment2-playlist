public class LabTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS  " + name);
        } else {
            failed++;
            System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        normalCases();
        boundaryCases();
        invalidCases();
        copyCases();

        System.out.println();
        System.out.println("Passed: " + passed + ", failed: " + failed);
    }

    private static void normalCases() {
        System.out.println("--- Normal ---");
        Artist artist = new Artist("Aru Nova", "pop", 2018);
        check("artist toString with a year", artist.toString().equals("Aru Nova (pop, since 2018)"));

        Song a = new Song("A", artist, 185);
        Song b = new Song("B", artist, 60);
        Song c = new Song("C", artist, 100);
        check("duration 185 is 3:05", a.duration().equals("3:05"));

        a.play();
        a.play();
        check("like after a play returns true", a.like());
        check("likeRate is 0.5, not integer division", a.likeRate() == 0.5);

        Playlist p = new Playlist("Mix", 5);
        p.add(a);
        p.add(b);
        p.add(c);
        check("totalSeconds is the sum", p.totalSeconds() == 345);
        check("moveUp swaps two songs", p.moveUp(2) && p.get(1) == c && p.get(2) == b);
        check("remove returns the song and leaves no gap",
                p.remove(0) == a && p.getCount() == 2 && p.get(0) == c && p.get(1) == b
                        && p.get(2) == null);

        Playlist other = new Playlist("Other", 2);
        other.add(b);
        other.playAll();
        check("shared song has the same plays in both playlists",
                p.get(1).getPlays() == 1 && other.get(0).getPlays() == 1);
        check("mostPlayed finds the song", p.mostPlayed() == b);
    }

    private static void boundaryCases() {
        System.out.println("--- Boundary ---");
        check("debut years 1900 and 2026 are kept",
                new Artist("A", "pop", 1900).getDebutYear() == 1900
                        && new Artist("A", "pop", 2026).getDebutYear() == 2026);
        check("debut years 1899 and 2027 become 0",
                new Artist("A", "pop", 1899).getDebutYear() == 0
                        && new Artist("A", "pop", 2027).getDebutYear() == 0);
        check("artist is active in the debut year", new Artist("A", "pop", 2018).isActiveIn(2018));
        check("seconds 1 and 3600 are kept",
                new Song("S", null, 1).getSeconds() == 1
                        && new Song("S", null, 3600).getSeconds() == 3600);
        check("seconds 0 and 3601 become 0",
                new Song("S", null, 0).getSeconds() == 0
                        && new Song("S", null, 3601).getSeconds() == 0);
        check("capacity 0 becomes 1, 101 becomes 100",
                new Playlist("P", 0).getCapacity() == 1
                        && new Playlist("P", 101).getCapacity() == 100);

        Song first = new Song("First", null, 10);
        Song second = new Song("Second", null, 10);
        Playlist p = new Playlist("P", 2);
        check("mostPlayed of an empty playlist is null", p.mostPlayed() == null);
        p.add(first);
        p.add(second);
        check("mostPlayed returns the first on a tie", p.mostPlayed() == first);
        check("remove the last song of a full playlist",
                p.remove(1) == second && p.getCount() == 1 && p.get(1) == null);
        check("likeRate without plays is 0.0", first.likeRate() == 0.0);
    }

    private static void invalidCases() {
        System.out.println("--- Invalid ---");
        Artist unknown = new Artist(null, "  ", -5);
        check("invalid artist gets unknown values",
                unknown.toString().equals("Unknown artist (other)") && !unknown.isActiveIn(2026));

        Song song = new Song(" ", null, -1);
        check("invalid song gets unknown values",
                song.getTitle().equals("Untitled")
                        && song.getArtist().getName().equals("Unknown artist")
                        && song.duration().equals("-:--"));
        check("like without a play is refused", !song.like() && song.getLikes() == 0);

        Playlist p = new Playlist(null, 2);
        check("null playlist name becomes New playlist", p.getName().equals("New playlist"));
        check("add(null) returns false", !p.add(null) && p.getCount() == 0);
        p.add(song);
        check("the same object is not added twice", !p.add(song) && p.getCount() == 1);
        p.add(new Song("B", null, 10));
        check("add to a full playlist returns false",
                !p.add(new Song("C", null, 10)) && p.getCount() == 2);
        check("get and remove with a bad index return null",
                p.get(-1) == null && p.get(2) == null && p.remove(-1) == null
                        && p.remove(2) == null && p.getCount() == 2);
        check("moveUp(0) and moveUp(count) change nothing",
                !p.moveUp(0) && !p.moveUp(2) && p.get(0) == song);
    }

    private static void copyCases() {
        System.out.println("--- Copy ---");
        Song a = new Song("A", null, 10);
        Playlist p = new Playlist("P", 5);
        p.add(a);
        Song[] copy = p.getSongs();
        check("getSongs has length count and the same objects", copy.length == 1 && copy[0] == a);
        copy[0] = null;
        check("changing the copy does not change the playlist", p.get(0) == a);
    }
}
