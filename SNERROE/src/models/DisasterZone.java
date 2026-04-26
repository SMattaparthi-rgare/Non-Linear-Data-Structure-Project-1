package models;

public class DisasterZone {

    private int zoneId;
    private String disasterType;
    private String location;

    /*
     * Constructor
     */
    public DisasterZone(int zoneId, String disasterType, String location) {
        this.zoneId = zoneId;
        this.disasterType = disasterType;
        this.location = location;
    }

    /*
     * Getters and Setters
     */
    public int getZoneId() {
        return zoneId;
    }

    public void setZoneId(int zoneId) {
        this.zoneId = zoneId;
    }

    public String getDisasterType() {
        return disasterType;
    }

    public void setDisasterType(String disasterType) {
        this.disasterType = disasterType;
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
        return "DisasterZone [ID=" + zoneId +
                ", Type=" + disasterType +
                ", Location=" + location + "]";
    }
}