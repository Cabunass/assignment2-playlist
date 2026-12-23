# Assignment 2. Playlist

## 1. What the program does

This is the core of a small music app. An `Artist` never changes after it is created. A `Song` belongs to one artist and counts its plays and likes. A `Playlist` keeps songs in a fixed order in an array, and one song object can be in several playlists. Bad input never crashes the program: it is stored as an unknown value or refused.

![Class diagram](docs/classes.png)

## 2. How to compile and run

Java 17 or newer is needed.

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

Output of `Main`:

![Main output](docs/screenshots/main.png)

![Main output, continued](docs/screenshots/main2.png)

All tests pass:

![LabTests output](docs/screenshots/tests.png)

## 3. Questions

**Why may `getArtist()` return the object itself, while `getSongs()` must return a new array?**
`Artist` is immutable: its fields are `final` and it has no setters, so nobody can damage a song through the returned artist. An array can always be changed. If `getSongs()` returned the inner array, other code could write `null` into it or replace a song, and `count` and the duplicate check would no longer be correct. With a copy, only the copy changes.

**Why is the link between `Playlist` and `Song` an aggregation?**
A playlist is a whole made of songs, but it does not own their life. Songs are created outside and passed to `add()`. A song still exists after `remove()` or without any playlist, and it can be in several playlists at once.

**One bug and how it was fixed.**
This bug was made on purpose, to see if the tests catch it. The loop in `remove()` ran to `i < count` instead of `i < count - 1`. On a full playlist it read `songs[i + 1]` after the end of the array, and `LabTests` stopped with `ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2` before the check "remove the last song of a full playlist". The fix is `i < count - 1`: the last song has no song after it to move, so its cell is only set to `null`.

## 4. Code completion
I used ChatGPT only to understand encapsulation,
aggregation, and how arrays work in Java.
It also helped me understand some errors
and how to fix them.
