package priorityqueue;

import java.util.PriorityQueue;
import models.EmergencyRequest;

public class EmergencyPriorityQueue {

    private PriorityQueue<EmergencyRequest> queue;

    /*
     * Constructor
     */
    public EmergencyPriorityQueue() {

        queue = new PriorityQueue<>(
            (a, b) -> b.getPriorityLevel() - a.getPriorityLevel()
        );
    }

    /*
     * Add Emergency Request
     */
    public void addRequest(EmergencyRequest request) {
        queue.add(request);
    }

    /*
     * Process Highest Priority Request
     */
    public EmergencyRequest processRequest() {
        return queue.poll();
    }

    /*
     * Display All Pending Requests
     */
    public void display() {

        System.out.println("=== Emergency Priority Queue ===");

        for (EmergencyRequest request : queue) {
            System.out.println(request);
        }
    }

    /*
     * Demo Method
     */
    public void demo() {

        addRequest(new EmergencyRequest(1, "Heart Attack", 5));
        addRequest(new EmergencyRequest(2, "Road Accident", 4));
        addRequest(new EmergencyRequest(3, "Minor Injury", 2));
        addRequest(new EmergencyRequest(4, "Fire Accident", 5));

        display();

        System.out.println("\nProcessing Highest Priority Emergency:");
        System.out.println(processRequest());
    }
}