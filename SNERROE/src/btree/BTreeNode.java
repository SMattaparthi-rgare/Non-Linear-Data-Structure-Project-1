package btree;

import java.util.ArrayList;
import java.util.List;

public class BTreeNode {

    int t; // Minimum degree
    List<Integer> keys;
    List<BTreeNode> children;
    boolean leaf;

    /*
     * Constructor
     */
    public BTreeNode(int t, boolean leaf) {
        this.t = t;
        this.leaf = leaf;

        keys = new ArrayList<>();
        children = new ArrayList<>();
    }
}