package hust.soict.hedspi.aims.media;

import hust.soict.hedspi.aims.exception.PlayerException;

public class Disc extends Media implements Playable {
    private int length;
    private String director;

    public Disc(int id, String title, String category, float cost, int length, String director) {
        super(id, title, category, cost);
        this.length = length;
        this.director = director;
    }

    public int getLength() { return length; }
    public String getDirector() { return director; }

    @Override
    public void play() throws PlayerException {
        if (getLength() <= 0) {
            System.err.println("ERROR: Disc length is invalid.");
            throw new PlayerException("ERROR: Disc length is invalid.");
        }
        System.out.println("Playing Disc: " + getTitle());
    }
}
