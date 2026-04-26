package bst;

public class ComplaintBST {

    private BSTNode root;

    /*
     * Constructor
     */
    public ComplaintBST() {
        root = null;
    }

    /*
     * Public Insert Method
     */
    public void insert(int citizenId, String citizenName, String complaintType) {
        root = insertRec(root, citizenId, citizenName, complaintType);
    }

    /*
     * Recursive Insert Logic
     */
    private BSTNode insertRec(BSTNode root, int citizenId,
                              String citizenName, String complaintType) {

        if (root == null) {
            return new BSTNode(citizenId, citizenName, complaintType);
        }

        if (citizenId < root.citizenId) {
            root.left = insertRec(root.left, citizenId, citizenName, complaintType);
        } else if (citizenId > root.citizenId) {
            root.right = insertRec(root.right, citizenId, citizenName, complaintType);
        }

        return root;
    }

    /*
     * Search Complaint by Citizen ID
     */
    public boolean search(int citizenId) {
        return searchRec(root, citizenId);
    }

    private boolean searchRec(BSTNode root, int citizenId) {

        if (root == null) {
            return false;
        }

        if (root.citizenId == citizenId) {
            return true;
        }

        if (citizenId < root.citizenId) {
            return searchRec(root.left, citizenId);
        }

        return searchRec(root.right, citizenId);
    }

    /*
     * Inorder Traversal
     */
    public void display() {
        System.out.println("Citizen Complaint Records (Sorted by ID):");
        inorder(root);
    }

    private void inorder(BSTNode root) {
        if (root != null) {
            inorder(root.left);

            System.out.println(
                "Citizen ID: " + root.citizenId +
                ", Name: " + root.citizenName +
                ", Complaint: " + root.complaintType
            );

            inorder(root.right);
        }
    }

    /*
     * Simple Insert Method for BenchmarkEngine
     */
    public void insert(int citizenId) {
        insert(citizenId, "Citizen-" + citizenId, "General Emergency");
    }

    /*
     * Demo Method
     */
    public void demo() {

        System.out.println("=== Complaint BST Demo ===");

        insert(101, "Ravi", "Medical Emergency");
        insert(55, "Priya", "Fire Accident");
        insert(150, "Suresh", "Flood Rescue");
        insert(75, "Anitha", "Ambulance Request");
        insert(120, "Kiran", "Road Accident");

        display();

        int searchId = 75;
        System.out.println("\nSearching for Citizen ID: " + searchId);

        if (search(searchId)) {
            System.out.println("Complaint Found.");
        } else {
            System.out.println("Complaint Not Found.");
        }
    }
}