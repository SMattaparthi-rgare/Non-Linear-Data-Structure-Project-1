package bst;

public class BSTNode {

    int citizenId;
    String citizenName;
    String complaintType;

    BSTNode left;
    BSTNode right;

    /*
     * Constructor
     */
    public BSTNode(int citizenId, String citizenName, String complaintType) {
        this.citizenId = citizenId;
        this.citizenName = citizenName;
        this.complaintType = complaintType;
        this.left = null;
        this.right = null;
    }
}