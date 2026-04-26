package models;

public class Road {

    private String source;
    private String destination;
    private int distance;

    /*
     * Constructor
     */
    public Road(String source, String destination, int distance) {
        this.source = source;
        this.destination = destination;
        this.distance = distance;
    }

    /*
     * Getters and Setters
     */
    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getDistance() {
        return distance;
    }

    public void setDistance(int distance) {
        this.distance = distance;
    }

    /*
     * toString() method
     */
    @Override
    public String toString() {
        return "Road [Source=" + source +
                ", Destination=" + destination +
                ", Distance=" + distance + " km]";
    }
}