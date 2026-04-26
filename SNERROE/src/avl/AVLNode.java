package avl;

public class AVLNode {

    int ambulanceId;
    String status;
    String location;
    int height;

    AVLNode left;
    AVLNode right;

    /*
     * Constructor
     */
    public AVLNode(int ambulanceId, String status, String location) {
        this.ambulanceId = ambulanceId;
        this.status = status;
        this.location = location;
        this.height = 1; // new node starts with height 1
        this.left = null;
        this.right = null;
    }
}