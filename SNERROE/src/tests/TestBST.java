package tests;

import datastructures.bst.ComplaintBST;
import datastructures.bst.BSTNode;
import exceptions.DataStructureException;

public class TestBST {

    public static void main(String[] args) {

        System.out.println("=== BST Test: Complaint System ===");

        ComplaintBST bst = new ComplaintBST();

        try {

            // Insert complaints (key = complaint ID)
            bst.insert(105, "Road damage in Chennai");
            bst.insert(101, "Water leakage in Hyderabad");
            bst.insert(120, "Electricity failure in Bangalore");
            bst.insert(110, "Flood alert in Vijayawada");
            bst.insert(130, "Bridge collapse warning in Vizag");

            System.out.println("\nInorder Traversal (Sorted Complaints):");
            bst.inorder();

            System.out.println("\n\nSearch Complaint ID 110:");
            String result = bst.search(110);
            System.out.println(result);

            System.out.println("\nDeleting Complaint ID 101...");
            bst.delete(101);

            System.out.println("\nInorder After Deletion:");
            bst.inorder();

        } catch (DataStructureException e) {

            System.out.println("BST Error Occurred:");
            System.out.println(e);
        }
    }
}