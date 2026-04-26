package models;

public class Hospital {

    private int hospitalId;
    private String hospitalName;
    private int availableBeds;

    /*
     * Constructor
     */
    public Hospital(int hospitalId, String hospitalName, int availableBeds) {
        this.hospitalId = hospitalId;
        this.hospitalName = hospitalName;
        this.availableBeds = availableBeds;
    }

    /*
     * Getters and Setters
     */
    public int getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(int hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public int getAvailableBeds() {
        return availableBeds;
    }

    public void setAvailableBeds(int availableBeds) {
        this.availableBeds = availableBeds;
    }

    /*
     * toString() method
     */
    @Override
    public String toString() {
        return "Hospital [ID=" + hospitalId +
                ", Name=" + hospitalName +
                ", Available Beds=" + availableBeds + "]";
    }
}