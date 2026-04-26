package fenwick;

public class FenwickTree {

    private int[] bit;
    private int size;

    /*
     * Constructor
     */
    public FenwickTree(int size) {
        this.size = size;
        bit = new int[size + 1];
    }

    /*
     * Update Value
     */
    public void update(int index, int value) {

        // Fenwick Tree uses 1-based indexing
        index++;

        while (index <= size) {
            bit[index] += value;
            index += index & (-index);
        }
    }

    /*
     * Prefix Sum Query
     */
    public int query(int index) {

        int sum = 0;

        // Convert to 1-based indexing
        index++;

        while (index > 0) {
            sum += bit[index];
            index -= index & (-index);
        }

        return sum;
    }

    /*
     * Range Sum Query
     */
    public int rangeQuery(int left, int right) {
        return query(right) - query(left - 1);
    }

    /*
     * Demo Method
     */
    public void demo() {

        System.out.println("=== Fenwick Tree Demo ===");

        int[] resources = {10, 20, 30, 40, 50};

        FenwickTree ft =
                new FenwickTree(resources.length);

        // Build tree
        for (int i = 0; i < resources.length; i++) {
            ft.update(i, resources[i]);
        }

        System.out.println(
                "Prefix Sum (0 to 3): " +
                ft.query(3)
        );

        System.out.println(
                "Range Sum (1 to 3): " +
                ft.rangeQuery(1, 3)
        );

        ft.update(2, 70);

        System.out.println(
                "After Update → Prefix Sum (0 to 3): " +
                ft.query(3)
        );
    }
}