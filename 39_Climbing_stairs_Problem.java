// Climbing stairs Problem

import java.io.*;
import java.util.*;

public class Solution {
    public static int climb(int n, int[] dp) {
        if (n <= 1) return 1;
        if (dp[n] != -1) return dp[n];
        return dp[n] = climb(n-1, dp) + climb(n-2, dp);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);
        System.out.println(climb(n, dp));
    }
}
