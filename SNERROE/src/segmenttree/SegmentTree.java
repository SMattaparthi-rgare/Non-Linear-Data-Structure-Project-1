package segmenttree;

public class SegmentTree {

    private int[] tree;
    private int n;

    /*
     * Constructor
     */
    public SegmentTree(int[] arr) {

        n = arr.length;
        tree = new int[4 * n];

        build(arr, 0, 0, n - 1);
    }

    /*
     * Build Segment Tree
     */
    private void build(int[] arr, int node, int start, int end) {

        // Leaf Node
        if (start == end) {
            tree[node] = arr[start];
            return;
        }

        int mid = (start + end) / 2;

        // Left Child
        build(arr, 2 * node + 1, start, mid);

        // Right Child
        build(arr, 2 * node + 2, mid + 1, end);

        // Parent Node = Sum of Children
        tree[node] =
                tree[2 * node + 1] +
                tree[2 * node + 2];
    }

    /*
     * Range Sum Query
     */
    public int query(int left, int right) {
        return query(0, 0, n - 1, left, right);
    }

    private int query(
            int node,
            int start,
            int end,
            int left,
            int right) {

        // No Overlap
        if (right < start || end < left)
            return 0;

        // Complete Overlap
        if (left <= start && end <= right)
            return tree[node];

        // Partial Overlap
        int mid = (start + end) / 2;

        int leftSum =
                query(2 * node + 1,
                        start,
                        mid,
                        left,
                        right);

        int rightSum =
                query(2 * node + 2,
                        mid + 1,
                        end,
                        left,
                        right);

        return leftSum + rightSum;
    }

    /*
     * Update Value
     */
    public void update(int index, int value) {
        update(0, 0, n - 1, index, value);
    }

    private void update(
            int node,
            int start,
            int end,
            int index,
            int value) {

        // Leaf Node
        if (start == end) {
            tree[node] = value;
            return;
        }

        int mid = (start + end) / 2;

        if (index <= mid) {
            update(2 * node + 1,
                    start,
                    mid,
                    index,
                    value);
        } else {
            update(2 * node + 2,
                    mid + 1,
                    end,
                    index,
                    value);
        }

        tree[node] =
                tree[2 * node + 1] +
                tree[2 * node + 2];
    }

    /*
     * Demo Method
     */
    public void demo() {

        int[] resources = {10, 20, 30, 40, 50};

        SegmentTree st = new SegmentTree(resources);

        System.out.println("=== Segment Tree Demo ===");

        System.out.println(
                "Range Sum (1 to 3): " +
                st.query(1, 3)
        );

        st.update(2, 100);

        System.out.println(
                "After Update → Range Sum (1 to 3): " +
                st.query(1, 3)
        );
    }
}