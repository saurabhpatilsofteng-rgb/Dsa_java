import java.util.*;

public class Main {

    // =========================================================
    // 1. Activity Selection
    // =========================================================

    static int activitySelection(int[] start, int[] finish) {

        int n = start.length;

        // Store activity as {start, finish}
        int[][] activities = new int[n][2];

        for (int i = 0; i < n; i++) {
            activities[i][0] = start[i];
            activities[i][1] = finish[i];
        }

        // Sort by finish time
        Arrays.sort(activities,
                (a, b) -> Integer.compare(a[1], b[1]));

        int count = 1;

        int lastFinish = activities[0][1];

        for (int i = 1; i < n; i++) {

            if (activities[i][0] >= lastFinish) {

                count++;

                lastFinish =
                        activities[i][1];
            }
        }

        return count;
    }


    // =========================================================
    // 2. Fractional Knapsack
    // =========================================================

    static double fractionalKnapsack(
            int[] weights,
            int[] values,
            int capacity) {

        int n = weights.length;

        double[][] items =
                new double[n][3];

        for (int i = 0; i < n; i++) {

            items[i][0] = weights[i];
            items[i][1] = values[i];

            // value / weight
            items[i][2] =
                    (double) values[i]
                    / weights[i];
        }

        // Sort by value/weight ratio
        Arrays.sort(items,
                (a, b) ->
                        Double.compare(
                                b[2],
                                a[2]
                        ));

        double totalValue = 0;

        for (int i = 0; i < n; i++) {

            int weight =
                    (int) items[i][0];

            int value =
                    (int) items[i][1];

            double ratio =
                    items[i][2];

            if (capacity >= weight) {

                capacity -= weight;

                totalValue += value;

            } else {

                totalValue +=
                        ratio * capacity;

                break;
            }
        }

        return totalValue;
    }


    // =========================================================
    // 3. Job Sequencing Problem
    // =========================================================

    static class Job {

        String id;
        int deadline;
        int profit;

        Job(String id, int deadline, int profit) {

            this.id = id;
            this.deadline = deadline;
            this.profit = profit;
        }
    }


    static int jobSequencing(Job[] jobs) {

        // Sort jobs by decreasing profit
        Arrays.sort(
                jobs,
                (a, b) ->
                        Integer.compare(
                                b.profit,
                                a.profit
                        )
        );

        int maxDeadline = 0;

        for (Job job : jobs) {

            maxDeadline =
                    Math.max(
                            maxDeadline,
                            job.deadline
                    );
        }

        boolean[] slots =
                new boolean[maxDeadline + 1];

        int totalProfit = 0;

        for (Job job : jobs) {

            // Find latest available slot
            for (int slot = job.deadline;
                 slot >= 1;
                 slot--) {

                if (!slots[slot]) {

                    slots[slot] = true;

                    totalProfit +=
                            job.profit;

                    break;
                }
            }
        }

        return totalProfit;
    }


    // =========================================================
    // 4. Minimum Number of Coins
    // =========================================================

    static int minimumCoins(
            int[] coins,
            int amount) {

        // Sort descending
        Arrays.sort(coins);

        int count = 0;

        for (int i = coins.length - 1;
             i >= 0;
             i--) {

            while (amount >= coins[i]) {

                amount -= coins[i];

                count++;
            }
        }

        if (amount != 0) {
            return -1;
        }

        return count;
    }


    // =========================================================
    // 5. Assign Cookies
    // =========================================================

    static int assignCookies(
            int[] children,
            int[] cookies) {

        Arrays.sort(children);
        Arrays.sort(cookies);

        int child = 0;
        int cookie = 0;

        while (child < children.length
                && cookie < cookies.length) {

            if (cookies[cookie]
                    >= children[child]) {

                child++;
            }

            cookie++;
        }

        return child;
    }


    // =========================================================
    // 6. Jump Game
    // =========================================================

    static boolean canJump(int[] nums) {

        int farthest = 0;

        for (int i = 0;
             i < nums.length;
             i++) {

            // Current index cannot be reached
            if (i > farthest) {
                return false;
            }

            farthest =
                    Math.max(
                            farthest,
                            i + nums[i]
                    );

            // Already reached the end
            if (farthest
                    >= nums.length - 1) {

                return true;
            }
        }

        return true;
    }


    // =========================================================
    // 7. Gas Station
    // =========================================================

    static int gasStation(
            int[] gas,
            int[] cost) {

        int totalGas = 0;
        int totalCost = 0;

        int currentGas = 0;

        int start = 0;

        for (int i = 0;
             i < gas.length;
             i++) {

            totalGas += gas[i];

            totalCost += cost[i];

            currentGas +=
                    gas[i] - cost[i];

            // Cannot continue from start
            if (currentGas < 0) {

                start = i + 1;

                currentGas = 0;
            }
        }

        // Total gas is insufficient
        if (totalGas < totalCost) {
            return -1;
        }

        return start;
    }


    // =========================================================
    // 8. Meeting Rooms
    // =========================================================

    static boolean canAttendAllMeetings(
            int[][] meetings) {

        // Sort by start time
        Arrays.sort(
                meetings,
                (a, b) ->
                        Integer.compare(
                                a[0],
                                b[0]
                        )
        );

        for (int i = 1;
             i < meetings.length;
             i++) {

            // Previous meeting overlaps
            // with current meeting
            if (meetings[i][0]
                    < meetings[i - 1][1]) {

                return false;
            }
        }

        return true;
    }


    // =========================================================
    // 9. Minimum Platforms
    // =========================================================

    static int minimumPlatforms(
            int[] arrival,
            int[] departure) {

        Arrays.sort(arrival);
        Arrays.sort(departure);

        int i = 0;
        int j = 0;

        int platforms = 0;
        int maxPlatforms = 0;

        while (i < arrival.length
                && j < departure.length) {

            if (arrival[i]
                    <= departure[j]) {

                platforms++;

                maxPlatforms =
                        Math.max(
                                maxPlatforms,
                                platforms
                        );

                i++;

            } else {

                platforms--;

                j++;
            }
        }

        return maxPlatforms;
    }


    // =========================================================
    // 10. Huffman Coding
    // =========================================================

    static class HuffmanNode {

        char character;
        int frequency;

        HuffmanNode left;
        HuffmanNode right;

        HuffmanNode(
                char character,
                int frequency) {

            this.character = character;
            this.frequency = frequency;
        }

        HuffmanNode(
                int frequency,
                HuffmanNode left,
                HuffmanNode right) {

            this.frequency = frequency;
            this.left = left;
            this.right = right;
        }
    }


    static void huffmanCoding(
            char[] characters,
            int[] frequencies) {

        PriorityQueue<HuffmanNode> pq =
                new PriorityQueue<>(
                        (a, b) ->
                                Integer.compare(
                                        a.frequency,
                                        b.frequency
                                )
                );

        // Add all characters
        for (int i = 0;
             i < characters.length;
             i++) {

            pq.add(
                    new HuffmanNode(
                            characters[i],
                            frequencies[i]
                    )
            );
        }

        // Build Huffman Tree
        while (pq.size() > 1) {

            HuffmanNode left =
                    pq.poll();

            HuffmanNode right =
                    pq.poll();

            HuffmanNode parent =
                    new HuffmanNode(
                            left.frequency
                                    + right.frequency,
                            left,
                            right
                    );

            pq.add(parent);
        }

        HuffmanNode root =
                pq.poll();

        System.out.println(
                "Huffman Codes:"
        );

        generateCodes(
                root,
                ""
        );
    }


    static void generateCodes(
            HuffmanNode node,
            String code) {

        if (node == null) {
            return;
        }

        // Leaf node
        if (node.left == null
                && node.right == null) {

            System.out.println(
                    node.character
                            + " = "
                            + code
            );

            return;
        }

        generateCodes(
                node.left,
                code + "0"
        );

        generateCodes(
                node.right,
                code + "1"
        );
    }


    // =========================================================
    // MAIN METHOD
    // =========================================================

    public static void main(String[] args) {

        System.out.println(
                "========== GREEDY ALGORITHMS ==========\n"
        );


        // -----------------------------------------------------
        // 1. Activity Selection
        // -----------------------------------------------------

        int[] start = {
                1, 3, 0, 5, 8, 5
        };

        int[] finish = {
                2, 4, 6, 7, 9, 9
        };

        System.out.println(
                "1. Activity Selection: "
                        + activitySelection(
                                start,
                                finish
                        )
        );


        // -----------------------------------------------------
        // 2. Fractional Knapsack
        // -----------------------------------------------------

        int[] weights = {
                10, 20, 30
        };

        int[] values = {
                60, 100, 120
        };

        int capacity = 50;

        System.out.println(
                "2. Fractional Knapsack: "
                        + fractionalKnapsack(
                                weights,
                                values,
                                capacity
                        )
        );


        // -----------------------------------------------------
        // 3. Job Sequencing
        // -----------------------------------------------------

        Job[] jobs = {

                new Job("J1", 2, 100),

                new Job("J2", 1, 19),

                new Job("J3", 2, 27),

                new Job("J4", 1, 25),

                new Job("J5", 3, 15)
        };

        System.out.println(
                "3. Job Sequencing Profit: "
                        + jobSequencing(jobs)
        );


        // -----------------------------------------------------
        // 4. Minimum Number of Coins
        // -----------------------------------------------------

        int[] coins = {
                1, 2, 5, 10
        };

        int amount = 18;

        System.out.println(
                "4. Minimum Coins for 18: "
                        + minimumCoins(
                                coins,
                                amount
                        )
        );


        // -----------------------------------------------------
        // 5. Assign Cookies
        // -----------------------------------------------------

        int[] children = {
                1, 2, 3
        };

        int[] cookies = {
                1, 1
        };

        System.out.println(
                "5. Assign Cookies: "
                        + assignCookies(
                                children,
                                cookies
                        )
        );


        // -----------------------------------------------------
        // 6. Jump Game
        // -----------------------------------------------------

        int[] jumps = {
                2, 3, 1, 1, 4
        };

        System.out.println(
                "6. Jump Game: "
                        + canJump(jumps)
        );


        // -----------------------------------------------------
        // 7. Gas Station
        // -----------------------------------------------------

        int[] gas = {
                1, 2, 3, 4, 5
        };

        int[] cost = {
                3, 4, 5, 1, 2
        };

        System.out.println(
                "7. Gas Station Starting Index: "
                        + gasStation(
                                gas,
                                cost
                        )
        );


        // -----------------------------------------------------
        // 8. Meeting Rooms
        // -----------------------------------------------------

        int[][] meetings = {

                {0, 30},

                {5, 10},

                {15, 20}
        };

        System.out.println(
                "8. Meeting Rooms: "
                        + canAttendAllMeetings(
                                meetings
                        )
        );


        // -----------------------------------------------------
        // 9. Minimum Platforms
        // -----------------------------------------------------

        int[] arrival = {
                900, 940, 950, 1100,
                1500, 1800
        };

        int[] departure = {
                910, 1200, 1120, 1130,
                1900, 2000
        };

        System.out.println(
                "9. Minimum Platforms: "
                        + minimumPlatforms(
                                arrival,
                                departure
                        )
        );


        // -----------------------------------------------------
        // 10. Huffman Coding
        // -----------------------------------------------------

        char[] characters = {
                'a', 'b', 'c', 'd', 'e', 'f'
        };

        int[] frequencies = {
                5, 9, 12, 13, 16, 45
        };

        System.out.println(
                "\n10. Huffman Coding:"
        );

        huffmanCoding(
                characters,
                frequencies
        );
    }
}