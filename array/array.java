package array;

import java.util.Arrays;

public class array-5 {

    //Max Profit (Buy & Sell Stock)

    public static int maxProfit(int[] prices) {
    int minPrice = Integer.MAX_VALUE;
    int maxProfit = 0;

    for (int price : prices) {
        if (price < minPrice) {
            minPrice = price;
        } else {
            maxProfit = Math.max(maxProfit, price - minPrice);
        }
    }
    return maxProfit;
}


//Jump Game
public static boolean canJump(int[] nums) {
    int maxReach = 0;

    for (int i = 0; i < nums.length; i++) {
        if (i > maxReach) return false;

        maxReach = Math.max(maxReach, i + nums[i]);
    }
    return true;
}


//Task Scheduler

public static int leastInterval(char[] tasks, int n) {
    int[] freq = new int[26];

    for (char t : tasks) {
        freq[t - 'A']++;
    }


    Arrays.sort(freq);
    int maxFreq = freq[25];

    int countMax = 0;
    for (int i = 25; i >= 0; i--) {
        if (freq[i] == maxFreq) countMax++;
        else break;
    }

    int partCount = maxFreq - 1;
    int partLength = n - (countMax - 1);
    int emptySlots = partCount * partLength;
    int availableTasks = tasks.length - maxFreq * countMax;
    int idles = Math.max(0, emptySlots - availableTasks);

    return tasks.length + idles;
}

public static void main(String[] args) {
    
}


    
}
