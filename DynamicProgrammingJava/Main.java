import java.util.*;

public class Main {

    // =========================================================
    // 1. Fibonacci using DP
    // =========================================================

    static int fibonacci(int n) {

        if (n <= 1) {
            return n;
        }

        int[] dp = new int[n + 1];

        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {

            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }


    // =========================================================
    // 2. Climbing Stairs
    // =========================================================

    static int climbStairs(int n) {

        if (n <= 2) {
            return n;
        }

        int[] dp = new int[n + 1];

        dp[1] = 1;
        dp[2] = 2;

        for (int i = 3; i <= n; i++) {

            dp[i] =
                    dp[i - 1]
                    + dp[i - 2];
        }

        return dp[n];
    }


    // =========================================================
    // 3. House Robber
    // =========================================================

    static int houseRobber(int[] houses) {

        int n = houses.length;

        if (n == 0) {
            return 0;
        }

        if (n == 1) {
            return houses[0];
        }

        int[] dp = new int[n];

        dp[0] = houses[0];

        dp[1] =
                Math.max(
                        houses[0],
                        houses[1]
                );

        for (int i = 2; i < n; i++) {

            dp[i] =
                    Math.max(
                            dp[i - 1],
                            dp[i - 2] + houses[i]
                    );
        }

        return dp[n - 1];
    }


    // =========================================================
    // 4. 0/1 Knapsack
    // =========================================================

    static int knapsack(
            int[] weights,
            int[] values,
            int capacity) {

        int n = weights.length;

        int[][] dp =
                new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {

            for (int w = 0;
                 w <= capacity;
                 w++) {

                // Do not take item
                dp[i][w] =
                        dp[i - 1][w];

                // Take item
                if (weights[i - 1] <= w) {

                    dp[i][w] =
                            Math.max(
                                    dp[i][w],
                                    values[i - 1]
                                    + dp[i - 1]
                                    [w - weights[i - 1]]
                            );
                }
            }
        }

        return dp[n][capacity];
    }


    // =========================================================
    // 5. Coin Change
    // Minimum number of coins
    // =========================================================

    static int coinChange(
            int[] coins,
            int amount) {

        int[] dp =
                new int[amount + 1];

        Arrays.fill(
                dp,
                amount + 1
        );

        dp[0] = 0;

        for (int i = 1;
             i <= amount;
             i++) {

            for (int coin : coins) {

                if (coin <= i) {

                    dp[i] =
                            Math.min(
                                    dp[i],
                                    1
                                    + dp[i - coin]
                            );
                }
            }
        }

        if (dp[amount] >
                amount) {

            return -1;
        }

        return dp[amount];
    }


    // =========================================================
    // 6. Longest Common Subsequence
    // =========================================================

    static int longestCommonSubsequence(
            String s1,
            String s2) {

        int m = s1.length();
        int n = s2.length();

        int[][] dp =
                new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {

            for (int j = 1; j <= n; j++) {

                if (s1.charAt(i - 1)
                        == s2.charAt(j - 1)) {

                    dp[i][j] =
                            1
                            + dp[i - 1][j - 1];

                } else {

                    dp[i][j] =
                            Math.max(
                                    dp[i - 1][j],
                                    dp[i][j - 1]
                            );
                }
            }
        }

        return dp[m][n];
    }


    // =========================================================
    // 7. Longest Increasing Subsequence
    // =========================================================

    static int longestIncreasingSubsequence(
            int[] arr) {

        int n = arr.length;

        if (n == 0) {
            return 0;
        }

        int[] dp =
                new int[n];

        Arrays.fill(
                dp,
                1
        );

        int answer = 1;

        for (int i = 1;
             i < n;
             i++) {

            for (int j = 0;
                 j < i;
                 j++) {

                if (arr[j] < arr[i]) {

                    dp[i] =
                            Math.max(
                                    dp[i],
                                    dp[j] + 1
                            );
                }
            }

            answer =
                    Math.max(
                            answer,
                            dp[i]
                    );
        }

        return answer;
    }


    // =========================================================
    // 8. Minimum Path Sum
    // =========================================================

    static int minimumPathSum(
            int[][] grid) {

        int rows =
                grid.length;

        int columns =
                grid[0].length;

        int[][] dp =
                new int[rows][columns];

        dp[0][0] =
                grid[0][0];

        // First row
        for (int j = 1;
             j < columns;
             j++) {

            dp[0][j] =
                    dp[0][j - 1]
                    + grid[0][j];
        }

        // First column
        for (int i = 1;
             i < rows;
             i++) {

            dp[i][0] =
                    dp[i - 1][0]
                    + grid[i][0];
        }

        // Remaining cells
        for (int i = 1;
             i < rows;
             i++) {

            for (int j = 1;
                 j < columns;
                 j++) {

                dp[i][j] =
                        grid[i][j]
                        + Math.min(
                                dp[i - 1][j],
                                dp[i][j - 1]
                        );
            }
        }

        return dp[rows - 1]
                 [columns - 1];
    }


    // =========================================================
    // 9. Subset Sum
    // =========================================================

    static boolean subsetSum(
            int[] arr,
            int target) {

        int n = arr.length;

        boolean[][] dp =
                new boolean[n + 1]
                            [target + 1];

        // Sum 0 is always possible
        dp[0][0] = true;

        for (int i = 1;
             i <= n;
             i++) {

            dp[i][0] = true;

            for (int sum = 1;
                 sum <= target;
                 sum++) {

                // Do not take element
                dp[i][sum] =
                        dp[i - 1][sum];

                // Take element
                if (arr[i - 1] <= sum) {

                    dp[i][sum] =
                            dp[i][sum]
                            ||
                            dp[i - 1]
                              [sum - arr[i - 1]];
                }
            }
        }

        return dp[n][target];
    }


    // =========================================================
    // 10. Longest Palindromic Subsequence
    // =========================================================

    static int longestPalindromicSubsequence(
            String s) {

        int n = s.length();

        int[][] dp =
                new int[n][n];

        // Every single character
        // is a palindrome
        for (int i = 0;
             i < n;
             i++) {

            dp[i][i] = 1;
        }

        // Length of substring
        // from 2 to n
        for (int length = 2;
             length <= n;
             length++) {

            for (int i = 0;
                 i <= n - length;
                 i++) {

                int j =
                        i + length - 1;

                if (s.charAt(i)
                        == s.charAt(j)) {

                    if (length == 2) {

                        dp[i][j] = 2;

                    } else {

                        dp[i][j] =
                                2
                                + dp[i + 1][j - 1];
                    }

                } else {

                    dp[i][j] =
                            Math.max(
                                    dp[i + 1][j],
                                    dp[i][j - 1]
                            );
                }
            }
        }

        return dp[0][n - 1];
    }


    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(String[] args) {

        System.out.println(
                "========== DYNAMIC PROGRAMMING ==========\n"
        );


        // -----------------------------------------------------
        // 1. Fibonacci using DP
        // -----------------------------------------------------

        int n1 = 10;

        System.out.println(
                "1. Fibonacci(10): "
                        + fibonacci(n1)
        );


        // -----------------------------------------------------
        // 2. Climbing Stairs
        // -----------------------------------------------------

        int stairs = 5;

        System.out.println(
                "2. Climbing Stairs(5): "
                        + climbStairs(stairs)
        );


        // -----------------------------------------------------
        // 3. House Robber
        // -----------------------------------------------------

        int[] houses = {
                2, 7, 9, 3, 1
        };

        System.out.println(
                "3. House Robber: "
                        + houseRobber(houses)
        );


        // -----------------------------------------------------
        // 4. 0/1 Knapsack
        // -----------------------------------------------------

        int[] weights = {
                1, 3, 4, 5
        };

        int[] values = {
                1, 4, 5, 7
        };

        int capacity = 7;

        System.out.println(
                "4. 0/1 Knapsack: "
                        + knapsack(
                                weights,
                                values,
                                capacity
                        )
        );


        // -----------------------------------------------------
        // 5. Coin Change
        // -----------------------------------------------------

        int[] coins = {
                1, 2, 5
        };

        int amount = 11;

        System.out.println(
                "5. Coin Change for 11: "
                        + coinChange(
                                coins,
                                amount
                        )
        );


        // -----------------------------------------------------
        // 6. Longest Common Subsequence
        // -----------------------------------------------------

        String s1 = "abcde";
        String s2 = "ace";

        System.out.println(
                "6. LCS: "
                        + longestCommonSubsequence(
                                s1,
                                s2
                        )
        );


        // -----------------------------------------------------
        // 7. Longest Increasing Subsequence
        // -----------------------------------------------------

        int[] arr7 = {
                10, 9, 2, 5, 3, 7, 101, 18
        };

        System.out.println(
                "7. LIS: "
                        + longestIncreasingSubsequence(
                                arr7
                        )
        );


        // -----------------------------------------------------
        // 8. Minimum Path Sum
        // -----------------------------------------------------

        int[][] grid = {

                {1, 3, 1},

                {1, 5, 1},

                {4, 2, 1}
        };

        System.out.println(
                "8. Minimum Path Sum: "
                        + minimumPathSum(grid)
        );


        // -----------------------------------------------------
        // 9. Subset Sum
        // -----------------------------------------------------

        int[] arr9 = {
                3, 34, 4, 12, 5, 2
        };

        int target = 9;

        System.out.println(
                "9. Subset Sum 9: "
                        + subsetSum(
                                arr9,
                                target
                        )
        );


        // -----------------------------------------------------
        // 10. Longest Palindromic Subsequence
        // -----------------------------------------------------

        String palindrome =
                "bbbab";

        System.out.println(
                "10. Longest Palindromic Subsequence: "
                        + longestPalindromicSubsequence(
                                palindrome
                        )
        );
    }
}