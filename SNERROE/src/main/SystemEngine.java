package main;

import java.util.ArrayList;
import java.util.List;

import models.Ambulance;
import models.Citizen;
import models.DisasterZone;
import models.EmergencyRequest;
import models.Hospital;
import models.Resource;
import models.RescueTeam;

public class SystemEngine {

    private List<Citizen> citizens;
    private List<Hospital> hospitals;
    private List<Ambulance> ambulances;
    private List<DisasterZone> disasterZones;
    private List<EmergencyRequest> emergencyRequests;
    private List<Resource> resources;
    private List<RescueTeam> rescueTeams;

    public SystemEngine() {
        citizens = new ArrayList<>();
        hospitals = new ArrayList<>();
        ambulances = new ArrayList<>();
        disasterZones = new ArrayList<>();
        emergencyRequests = new ArrayList<>();
        resources = new ArrayList<>();
        rescueTeams = new ArrayList<>();
    }

    /*
     * Load initial sample data
     */
    public void initializeSystem() {

        System.out.println("Initializing Emergency Response System...");

        // Citizens
        citizens.add(new Citizen(101, "Ravi", "Hyderabad"));
        citizens.add(new Citizen(102, "Priya", "Vijayawada"));

        // Hospitals
        hospitals.add(new Hospital(1, "Apollo Hospital", 120));
        hospitals.add(new Hospital(2, "Care Hospital", 80));

        // Ambulances
        ambulances.add(new Ambulance(1, "Available", "Madhapur"));
        ambulances.add(new Ambulance(2, "Busy", "Gachibowli"));

        // Disaster Zones
        disasterZones.add(new DisasterZone(1, "Flood Zone", "Warangal"));
        disasterZones.add(new DisasterZone(2, "Fire Zone", "Khammam"));

        // Emergency Requests
        emergencyRequests.add(
                new EmergencyRequest(1, "Medical Emergency", 5));

        emergencyRequests.add(
                new EmergencyRequest(2, "Fire Accident", 4));

        // Resources
        resources.add(new Resource(1, "Oxygen Cylinders", 200));
        resources.add(new Resource(2, "Food Packets", 500));

        // Rescue Teams
        rescueTeams.add(new RescueTeam(1, "NDRF Team Alpha", 20));
        rescueTeams.add(new RescueTeam(2, "Fire Rescue Team", 15));

        System.out.println("System Initialization Completed Successfully.\n");
    }

    /*
     * Display all loaded system data
     */
    public void displaySystemStatus() {

        System.out.println("=========== SYSTEM STATUS ===========");

        System.out.println("\nCitizens Registered: " + citizens.size());
        for (Citizen c : citizens) {
            System.out.println(c);
        }

        System.out.println("\nHospitals Available: " + hospitals.size());
        for (Hospital h : hospitals) {
            System.out.println(h);
        }

        System.out.println("\nAmbulances Available: " + ambulances.size());
        for (Ambulance a : ambulances) {
            System.out.println(a);
        }

        System.out.println("\nDisaster Zones Active: " + disasterZones.size());
        for (DisasterZone d : disasterZones) {
            System.out.println(d);
        }

        System.out.println("\nEmergency Requests: " + emergencyRequests.size());
        for (EmergencyRequest e : emergencyRequests) {
            System.out.println(e);
        }

        System.out.println("\nResources Available: " + resources.size());
        for (Resource r : resources) {
            System.out.println(r);
        }

        System.out.println("\nRescue Teams Active: " + rescueTeams.size());
        for (RescueTeam t : rescueTeams) {
            System.out.println(t);
        }

        System.out.println("\n=====================================");
    }

    /*
     * Simulate emergency dispatch
     */
    public void simulateEmergencyDispatch() {

        System.out.println("\nSimulating Emergency Dispatch...");

        if (ambulances.isEmpty() || hospitals.isEmpty()) {
            System.out.println("No Ambulances or Hospitals Available!");
            return;
        }

        Ambulance assignedAmbulance = ambulances.get(0);
        Hospital assignedHospital = hospitals.get(0);

        System.out.println("Assigned Ambulance: " + assignedAmbulance);
        System.out.println("Assigned Hospital: " + assignedHospital);

        System.out.println("Emergency handled successfully.\n");
    }

    /*
     * Full demo method
     */
    public void demo() {
        initializeSystem();
        displaySystemStatus();
        simulateEmergencyDispatch();
    }
}