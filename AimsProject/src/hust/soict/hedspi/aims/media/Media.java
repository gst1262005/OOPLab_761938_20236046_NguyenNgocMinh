package hust.soict.hedspi.aims.media;

import java.util.Comparator;

public abstract class Media implements Comparable<Media> {
    private int id;
    private String title;
    private String category;
    private float cost;

    public Media(int id, String title, String category, float cost) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.cost = cost;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public float getCost() { return cost; }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Media)) {
            return false;
        }
        Media other = (Media) obj;
        if (this.title == null || other.title == null) {
            return false;
        }
        return this.title.equalsIgnoreCase(other.title)
                && Float.compare(this.cost, other.cost) == 0;
    }

    @Override
    public int compareTo(Media other) {
        if (other == null) {
            throw new NullPointerException();
        }
        int titleCompare = this.getTitle().compareToIgnoreCase(other.getTitle());
        if (titleCompare != 0) {
            return titleCompare;
        }
        return Float.compare(this.getCost(), other.getCost());
    }

    @Override
    public String toString() {
        return "Media - " + title + " - " + category + " - Cost: " + cost + " $";
    }

    public static final Comparator<Media> COMPARE_BY_TITLE_COST = new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE = new MediaComparatorByCostTitle();
}
