package btree;

public class HospitalBTree {

    private BTreeNode root;
    private int t; // Minimum degree

    /*
     * Constructor
     */
    public HospitalBTree(int t) {
        this.root = null;
        this.t = t;
    }

    /*
     * Search Key
     */
    public boolean search(int key) {
        return search(root, key);
    }

    private boolean search(BTreeNode node, int key) {
        if (node == null)
            return false;

        int i = 0;

        while (i < node.keys.size() && key > node.keys.get(i))
            i++;

        if (i < node.keys.size() && node.keys.get(i) == key)
            return true;

        if (node.leaf)
            return false;

        return search(node.children.get(i), key);
    }

    /*
     * Insert Key
     */
    public void insert(int key) {

        if (root == null) {
            root = new BTreeNode(t, true);
            root.keys.add(key);
            return;
        }

        // Root Full → Split
        if (root.keys.size() == (2 * t - 1)) {

            BTreeNode newRoot = new BTreeNode(t, false);
            newRoot.children.add(root);

            splitChild(newRoot, 0, root);

            int i = 0;
            if (newRoot.keys.get(0) < key)
                i++;

            insertNonFull(newRoot.children.get(i), key);

            root = newRoot;
        } else {
            insertNonFull(root, key);
        }
    }

    /*
     * Insert into Non-Full Node
     */
    private void insertNonFull(BTreeNode node, int key) {

        int i = node.keys.size() - 1;

        if (node.leaf) {

            node.keys.add(0); // placeholder

            while (i >= 0 && key < node.keys.get(i)) {
                node.keys.set(i + 1, node.keys.get(i));
                i--;
            }

            node.keys.set(i + 1, key);

        } else {

            while (i >= 0 && key < node.keys.get(i))
                i--;

            i++;

            if (node.children.get(i).keys.size() == (2 * t - 1)) {

                splitChild(node, i, node.children.get(i));

                if (key > node.keys.get(i))
                    i++;
            }

            insertNonFull(node.children.get(i), key);
        }
    }

    /*
     * Split Child
     */
    private void splitChild(BTreeNode parent, int index, BTreeNode fullChild) {

        BTreeNode newNode = new BTreeNode(t, fullChild.leaf);

        // Move last (t-1) keys
        for (int j = 0; j < t - 1; j++) {
            newNode.keys.add(fullChild.keys.remove(t));
        }

        // Move children if not leaf
        if (!fullChild.leaf) {
            for (int j = 0; j < t; j++) {
                newNode.children.add(fullChild.children.remove(t));
            }
        }

        // Middle key moves up
        int middleKey = fullChild.keys.remove(t - 1);

        parent.children.add(index + 1, newNode);
        parent.keys.add(index, middleKey);
    }

    /*
     * Display Traversal
     */
    public void display() {
        System.out.println("Hospital Records (B-Tree Traversal):");
        traverse(root);
        System.out.println();
    }

    private void traverse(BTreeNode node) {

        if (node == null)
            return;

        int i;

        for (i = 0; i < node.keys.size(); i++) {

            if (!node.leaf)
                traverse(node.children.get(i));

            System.out.print(node.keys.get(i) + " ");
        }

        if (!node.leaf)
            traverse(node.children.get(i));
    }

    /*
     * Demo Method
     */
    public void demo() {

        System.out.println("=== Hospital B-Tree Demo ===");

        insert(100);
        insert(200);
        insert(300);
        insert(400);
        insert(500);
        insert(250);
        insert(150);

        display();

        int searchKey = 250;

        System.out.println("\nSearching Hospital ID: " + searchKey);

        if (search(searchKey)) {
            System.out.println("Hospital Record Found.");
        } else {
            System.out.println("Hospital Record Not Found.");
        }
    }
}