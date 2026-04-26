package dp;

public class RescueOptimizationDP {

    /*
     * Problem:
     * Maximum number of people rescued
     * within limited resources (time / capacity)
     *
     * This is similar to 0/1 Knapsack Problem.
     */

    public int maximizeRescue(int[] people, int[] cost, int capacity) {

        int n = people.length;

        int[][] dp = new int[n + 1][capacity + 1];

        // Build DP table
        for (int i = 1; i <= n; i++) {

            for (int w = 1; w <= capacity; w++) {

                // If current rescue operation cost is more than capacity
                if (cost[i - 1] > w) {
                    dp[i][w] = dp[i - 1][w];
                }
                else {

                    // Choose max of:
                    // 1. Not taking current rescue
                    // 2. Taking current rescue
                    dp[i][w] = Math.max(
                            dp[i - 1][w],
                            people[i - 1] + dp[i - 1][w - cost[i - 1]]
                    );
                }
            }
        }

        return dp[n][capacity];
    }

    /*
     * Space Optimized Version
     */
    public int maximizeRescueOptimized(int[] people, int[] cost, int capacity) {

        int[] dp = new int[capacity + 1];

        for (int i = 0; i < people.length; i++) {

            for (int w = capacity; w >= cost[i]; w--) {

                dp[w] = Math.max(
                        dp[w],
                        people[i] + dp[w - cost[i]]
                );
            }
        }

        return dp[capacity];
    }

    /*
     * Demo Method
     */
    public void demo() {

        System.out.println("=== Rescue Optimization DP ===");

        int[] people = {10, 20, 30, 40};
        int[] cost   = {1, 3, 4, 5};

        int capacity = 7;

        int result = maximizeRescue(people, cost, capacity);

        System.out.println("Maximum People Rescued: " + result);

        int result2 = maximizeRescueOptimized(people, cost, capacity);

        System.out.println("Optimized Result: " + result2);
    }
}