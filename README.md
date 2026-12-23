1)

This program is the core of a simple music app written in Java. It has artists, songs and playlists. Each song belongs to one artist and counts how many times it was played and liked. A playlist keeps songs in a fixed order, and the same song can be in several playlists. All fields are private, and invalid input is replaced with "unknown" values.


2)

<img width="1353" height="546" alt="tests_output" src="https://github.com/user-attachments/assets/cade8165-db2d-459a-b5c9-21d79373781f" /> 
Test output


<img width="1386" height="627" alt="main_output" src="https://github.com/user-attachments/assets/14a7f87a-b8c0-4ae5-acfa-55c16361441f" />
<img width="1432" height="612" alt="main_output (2)" src="https://github.com/user-attachments/assets/3c17cc99-a8c0-4855-8fbb-c1e2c5a7fe34" /> 
Main output



3)

Why may getArtist() return the object itself, while getSongs() must return a new array?

Artist is immutable (final fields and no setters), so returning a reference cannot break encapsulation or mutate artist state. By contrast, Playlist's internal songs array is mutable (shifting on removal, swapping, nulling trailing slots) and holds null placeholders past count; returning a new array of length count prevents callers from corrupting the playlist's invariants.

Why is the link between Playlist and Song an aggregation?

A Song exists independently of any Playlist: the same song instance can appear in multiple playlists at once (checked with ==) and survives both removal from a playlist and destruction of the playlist.

One bug I met and how I fixed it:

While implementing remove(int index), I initially forgot to shift subsequent elements left and clear the final occupied slot (songs[count - 1]), leaving gaps and a stale reference. I fixed it by shifting elements in a loop, decrementing count, and setting songs[count] = null.



4)

Claude and ChatGPT were used to verify the code for all tasks, prepare additional tests, and assist with uploading the project to GitHub.
