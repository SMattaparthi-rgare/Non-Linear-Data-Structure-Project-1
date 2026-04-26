package tests;

import avl.AmbulanceAVL;
import exceptions.DataStructureException;

public class TestAVL {

    public static void main(String[] args) {

        System.out.println("=== AVL Tree Test: Ambulance System ===");

        AmbulanceAVL avl = new AmbulanceAVL();

        try {

            // Insert ambulance records (key = Ambulance ID, value = priority/load)
            avl.insert(200, "Chennai - Available");
            avl.insert(150, "Hyderabad - Busy");
            avl.insert(250, "Bangalore - Available");
            avl.insert(100, "Vijayawada - Maintenance");
            avl.insert(180, "Visakhapatnam - Available");
            avl.insert(300, "Guntur - Available");
            avl.insert(120, "Tirupati - Busy");

            System.out.println("\nInorder Traversal (Balanced AVL):");
            avl.inorder();

            System.out.println("\n\nSearch Ambulance ID 180:");
            System.out.println(avl.search(180));

            System.out.println("\nDeleting Ambulance ID 150...");
            avl.delete(150);

            System.out.println("\nInorder After Deletion:");
            avl.inorder();

            System.out.println("\nAVL Tree Height Check:");
            System.out.println("Height: " + avl.getHeight());

        } catch (DataStructureException e) {

            System.out.println("AVL Error Occurred:");
            System.out.println(e);
        }
    }
}