// 0/1 KnapSack

import java.io.*;
import java.util.*;

public class Solution {
    public static int knapsack(int[] wt, int[] val, int W, int n) {
        int[][] dp = new int[n+1][W+1];
        for(int i=1; i<=n; i++) {
            for(int w=1; w<=W; w++) {
                if(wt[i-1] <= w)
                    dp[i][w] = Math.max(val[i-1] + dp[i-1][w - wt[i-1]], dp[i-1][w]);
                else
                    dp[i][w] = dp[i-1][w];
            }
        }
        return dp[n][W];
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        int[] wt = new int[n];
        int[] val = new int[n];
        for(int i=0;i<n;i++) {
            String[] p = br.readLine().trim().split(" ");
            wt[i] = Integer.parseInt(p[0]);
            val[i] = Integer.parseInt(p[1]);
        }
        int W = Integer.parseInt(br.readLine().trim());
        System.out.println(knapsack(wt, val, W, n));
    }
}
