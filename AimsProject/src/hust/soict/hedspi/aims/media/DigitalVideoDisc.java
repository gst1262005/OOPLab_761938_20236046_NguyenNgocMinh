package hust.soict.hedspi.aims.media;

import hust.soict.hedspi.aims.exception.PlayerException;

public class DigitalVideoDisc extends Media implements Playable {
    private static int idCounter = 0;
    private String director;
    private int length;

    public DigitalVideoDisc(int id, String title, String category, String director, int length, float cost) {
        super(id, title, category, cost);
        this.director = director;
        this.length = length;
    }

    public DigitalVideoDisc(String title, String category, String director, int length, float cost) {
        super(++idCounter, title, category, cost);
        this.director = director;
        this.length = length;
    }

    public DigitalVideoDisc(String title, String category, float cost) {
        super(++idCounter, title, category, cost);
        this.director = "Unknown";
        this.length = 0;
    }

    public String getDirector() { return director; }
    public int getLength() { return length; }

    @Override
    public String toString() {
        return "DVD - " + getTitle() + " - " + getCategory() + " - "
               + director + " - " + length + ": " + getCost() + " $";
    }

    @Override
    public void play() throws PlayerException {
        if (getLength() <= 0) {
            System.err.println("ERROR: DVD track length is invalid.");
            throw new PlayerException("ERROR: DVD track length is invalid.");
        }
        System.out.println("Playing DVD: " + getTitle() + " - Length: " + getLength());
    }

    public boolean isMatch(String title) {
        return getTitle().equalsIgnoreCase(title);
    }
}
