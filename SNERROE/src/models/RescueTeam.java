package models;

public class RescueTeam {

    private int teamId;
    private String teamName;
    private int teamSize;

    /*
     * Constructor
     */
    public RescueTeam(int teamId, String teamName, int teamSize) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.teamSize = teamSize;
    }

    /*
     * Getters and Setters
     */
    public int getTeamId() {
        return teamId;
    }

    public void setTeamId(int teamId) {
        this.teamId = teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public int getTeamSize() {
        return teamSize;
    }

    public void setTeamSize(int teamSize) {
        this.teamSize = teamSize;
    }

    /*
     * toString() method
     */
    @Override
    public String toString() {
        return "RescueTeam [ID=" + teamId +
                ", Name=" + teamName +
                ", Team Size=" + teamSize + "]";
    }
}