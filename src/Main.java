public class Main {
    public static void main(String[] args) {
        System.out.println("=== Artists and songs ===");
        Artist aru = new Artist("Aru Nova", "pop", 2018);
        Artist steppe = new Artist("Steppe Echo", "rock", 2009);
        System.out.println(aru);
        System.out.println(steppe);
        System.out.println("Aru Nova active in 2017: " + aru.isActiveIn(2017));
        System.out.println("Aru Nova active in 2018: " + aru.isActiveIn(2018));

        Song lights = new Song("City Lights", aru, 185);
        Song rain = new Song("Summer Rain", aru, 214); // the same artist object
        Song malik = new Song("Malik", steppe, 242);
        Song road = new Song("Long Road", steppe, 309);
        System.out.println("Same artist object: " + (lights.getArtist() == rain.getArtist()));

        System.out.println("\n=== Invalid data ===");
        Artist badArtist = new Artist("   ", null, 1500);
        Song badSong = new Song(null, null, -20);
        System.out.println(badArtist);
        System.out.println(badSong);

        System.out.println("\n=== Two playlists ===");
        Playlist morning = new Playlist("Morning", 5);
        morning.add(lights);
        morning.add(rain);
        morning.add(malik);
        Playlist trip = new Playlist("Road trip", 3);
        trip.add(road);
        trip.add(malik); // shared song
        System.out.println("Add the same song again: " + morning.add(lights));

        System.out.println("Like before any play: " + lights.like());
        morning.playAll();
        morning.playAll();
        trip.playAll();
        lights.like();
        malik.like();
        malik.like();
        morning.printReport();
        System.out.println();
        trip.printReport();
        System.out.println("Like rate of " + malik.getTitle() + ": "
                + String.format("%.2f", malik.likeRate()));

        System.out.println("\n=== Shared song ===");
        System.out.println("Plays in Morning:   " + morning.get(2).getPlays());
        System.out.println("Plays in Road trip: " + trip.get(1).getPlays());
        System.out.println("Same object: " + (morning.get(2) == trip.get(1)));

        System.out.println("\n=== mostPlayed, moveUp, remove ===");
        System.out.println("Most played: " + morning.mostPlayed());
        System.out.println("moveUp(2): " + morning.moveUp(2));
        System.out.println("moveUp(0): " + morning.moveUp(0));
        morning.printReport();
        System.out.println("remove(0): " + morning.remove(0));
        System.out.println("remove(9): " + morning.remove(9));
        morning.printReport();

        System.out.println("\n=== getSongs() returns a copy ===");
        Song[] copy = morning.getSongs();
        copy[0] = null;
        System.out.println("copy[0] after the change: " + copy[0]);
        System.out.println("Playlist still has:       " + morning.get(0));
    }
}
