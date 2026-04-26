package avl;

public class AmbulanceAVL {

    private AVLNode root;

    /*
     * Constructor
     */
    public AmbulanceAVL() {
        root = null;
    }

    /*
     * Get Height
     */
    private int height(AVLNode node) {
        if (node == null)
            return 0;
        return node.height;
    }

    /*
     * Get Balance Factor
     */
    private int getBalance(AVLNode node) {
        if (node == null)
            return 0;
        return height(node.left) - height(node.right);
    }

    /*
     * Right Rotation
     */
    private AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        // Update heights
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    /*
     * Left Rotation
     */
    private AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        // Update heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    /*
     * Public Insert Method
     */
    public void insert(int ambulanceId, String status, String location) {
        root = insertRec(root, ambulanceId, status, location);
    }

    /*
     * Recursive Insert + Balancing Logic
     */
    private AVLNode insertRec(AVLNode node,
                              int ambulanceId,
                              String status,
                              String location) {

        // Normal BST Insert
        if (node == null)
            return new AVLNode(ambulanceId, status, location);

        if (ambulanceId < node.ambulanceId)
            node.left = insertRec(node.left, ambulanceId, status, location);

        else if (ambulanceId > node.ambulanceId)
            node.right = insertRec(node.right, ambulanceId, status, location);

        else
            return node; // duplicate not allowed

        // Update height
        node.height = 1 + Math.max(height(node.left), height(node.right));

        // Get balance factor
        int balance = getBalance(node);

        /*
         * 4 Rotation Cases
         */

        // Left Left Case
        if (balance > 1 && ambulanceId < node.left.ambulanceId)
            return rightRotate(node);

        // Right Right Case
        if (balance < -1 && ambulanceId > node.right.ambulanceId)
            return leftRotate(node);

        // Left Right Case
        if (balance > 1 && ambulanceId > node.left.ambulanceId) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left Case
        if (balance < -1 && ambulanceId < node.right.ambulanceId) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    /*
     * Search Ambulance by ID
     */
    public boolean search(int ambulanceId) {
        return searchRec(root, ambulanceId);
    }

    private boolean searchRec(AVLNode node, int ambulanceId) {

        if (node == null)
            return false;

        if (node.ambulanceId == ambulanceId)
            return true;

        if (ambulanceId < node.ambulanceId)
            return searchRec(node.left, ambulanceId);

        return searchRec(node.right, ambulanceId);
    }

    /*
     * Display Inorder Traversal
     */
    public void display() {
        System.out.println("Ambulance Records (Sorted by ID):");
        inorder(root);
    }

    private void inorder(AVLNode node) {
        if (node != null) {
            inorder(node.left);

            System.out.println(
                "Ambulance ID: " + node.ambulanceId +
                ", Status: " + node.status +
                ", Location: " + node.location
            );

            inorder(node.right);
        }
    }

    /*
     * Simple Insert Method for BenchmarkEngine
     */
    public void insert(int ambulanceId) {
        insert(ambulanceId, "Available", "Default Location");
    }

    /*
     * Demo Method
     */
    public void demo() {

        System.out.println("=== Ambulance AVL Demo ===");

        insert(30, "Available", "Madhapur");
        insert(20, "Busy", "Gachibowli");
        insert(40, "Available", "Warangal");
        insert(10, "Available", "Khammam");
        insert(25, "Busy", "Hyderabad");

        display();

        int searchId = 25;
        System.out.println("\nSearching for Ambulance ID: " + searchId);

        if (search(searchId)) {
            System.out.println("Ambulance Found.");
        } else {
            System.out.println("Ambulance Not Found.");
        }
    }
}