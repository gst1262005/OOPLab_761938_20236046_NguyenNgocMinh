package hust.soict.hedspi.aims.media;

import hust.soict.hedspi.aims.exception.PlayerException;

public class Track extends Media implements Playable {
    private int length;

    public Track(String title, int length) {
        super(0, title, "Track", 0f);
        this.length = length;
    }

    public int getLength() { return length; }

    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Track) {
            Track other = (Track) obj;
            return this.getTitle().equalsIgnoreCase(other.getTitle()) && this.length == other.length;
        }
        return false;
    }

    @Override
    public void play() throws PlayerException {
        if (length <= 0) {
            System.err.println("ERROR: Track length is invalid.");
            throw new PlayerException("ERROR: Track length is invalid.");
        }
        System.out.println("Playing track: " + getTitle() + " - Length: " + length);
    }

    @Override
    public String toString() {
        return "Track - " + getTitle() + " - " + length;
    }
}
