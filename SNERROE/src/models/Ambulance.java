package models;

public class Ambulance {

    private int ambulanceId;
    private String status;
    private String location;

    /*
     * Constructor
     */
    public Ambulance(int ambulanceId, String status, String location) {
        this.ambulanceId = ambulanceId;
        this.status = status;
        this.location = location;
    }

    /*
     * Getters and Setters
     */
    public int getAmbulanceId() {
        return ambulanceId;
    }

    public void setAmbulanceId(int ambulanceId) {
        this.ambulanceId = ambulanceId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    /*
     * toString() method
     */
    @Override
    public String toString() {
        return "Ambulance [ID=" + ambulanceId +
                ", Status=" + status +
                ", Location=" + location + "]";
    }
}