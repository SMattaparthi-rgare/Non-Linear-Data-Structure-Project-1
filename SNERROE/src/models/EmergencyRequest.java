package models;

public class EmergencyRequest {

    private int requestId;
    private String emergencyType;
    private int priorityLevel;

    /*
     * Constructor
     */
    public EmergencyRequest(int requestId, String emergencyType, int priorityLevel) {
        this.requestId = requestId;
        this.emergencyType = emergencyType;
        this.priorityLevel = priorityLevel;
    }

    /*
     * Getters and Setters
     */
    public int getRequestId() {
        return requestId;
    }

    public void setRequestId(int requestId) {
        this.requestId = requestId;
    }

    public String getEmergencyType() {
        return emergencyType;
    }

    public void setEmergencyType(String emergencyType) {
        this.emergencyType = emergencyType;
    }

    public int getPriorityLevel() {
        return priorityLevel;
    }

    public void setPriorityLevel(int priorityLevel) {
        this.priorityLevel = priorityLevel;
    }

    /*
     * toString() method
     */
    @Override
    public String toString() {
        return "EmergencyRequest [ID=" + requestId +
                ", Type=" + emergencyType +
                ", Priority=" + priorityLevel + "]";
    }
}