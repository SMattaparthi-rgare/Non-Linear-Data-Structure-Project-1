package models;

public class Citizen {

    private int citizenId;
    private String name;
    private String location;

    /*
     * Constructor
     */
    public Citizen(int citizenId, String name, String location) {
        this.citizenId = citizenId;
        this.name = name;
        this.location = location;
    }

    /*
     * Getters and Setters
     */
    public int getCitizenId() {
        return citizenId;
    }

    public void setCitizenId(int citizenId) {
        this.citizenId = citizenId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
        return "Citizen [ID=" + citizenId +
                ", Name=" + name +
                ", Location=" + location + "]";
    }
}