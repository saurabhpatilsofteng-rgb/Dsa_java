package string;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

public class string_6 {

    //Minimum Insertions to Form Palindrome
    public static int minInsertions(String s) {
    String rev = new StringBuilder(s).reverse().toString();
    int n = s.length();

    int[][] dp = new int[n + 1][n + 1];

    for (int i = 1; i <= n; i++) {
        for (int j = 1; j <= n; j++) {
            if (s.charAt(i - 1) == rev.charAt(j - 1)) {
                dp[i][j] = 1 + dp[i - 1][j - 1];
            } else {
                dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
            }
        }
    }

    int lps = dp[n][n];
    return n - lps;
}


//Word Wrap
public static int wordWrap(int[] words, int maxWidth) {
    int n = words.length;
    int[] dp = new int[n];

    for (int i = n - 1; i >= 0; i--) {
        int length = -1;
        dp[i] = Integer.MAX_VALUE;

        for (int j = i; j < n; j++) {
            length += words[j] + 1;

            if (length > maxWidth) break;

            int cost = (j == n - 1) ? 0 :
                (maxWidth - length) * (maxWidth - length);

            dp[i] = Math.min(dp[i], cost + (j + 1 < n ? dp[j + 1] : 0));
        }
    }

    return dp[0];
}


//Word Break 

public static boolean wordBreak(String s, List<String> dict) {
    Set<String> set = new HashSet<>(dict);
    boolean[] dp = new boolean[s.length() + 1];

    dp[0] = true;

    for (int i = 1; i <= s.length(); i++) {
        for (int j = 0; j < i; j++) {
            if (dp[j] && set.contains(s.substring(j, i))) {
                dp[i] = true;
                break;
            }
        }
    }

    return dp[s.length()];
}

//Word Ladder
public static int ladderLength(String begin, String end, List<String> wordList) {
    Set<String> set = new HashSet<>(wordList);
    if (!set.contains(end)) return 0;

    Queue<String> q = new LinkedList<>();
    q.add(begin);

    int level = 1;

    while (!q.isEmpty()) {
        int size = q.size();

        for (int i = 0; i < size; i++) {
            String word = q.poll();

            if (word.equals(end)) return level;

            char[] arr = word.toCharArray();

            for (int j = 0; j < arr.length; j++) {
                char original = arr[j];

                for (char c = 'a'; c <= 'z'; c++) {
                    arr[j] = c;
                    String newWord = new String(arr);

                    if (set.contains(newWord)) {
                        q.add(newWord);
                        set.remove(newWord);
                    }
                }

                arr[j] = original;
            }
        }

        level++;
    }

    return 0;
}
    
}
