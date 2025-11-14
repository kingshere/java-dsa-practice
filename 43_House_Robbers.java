// House Robbers

import java.io.*;
import java.util.*;

public class Solution {
    public static long rob(int[] a) {
        int n = a.length;
        if (n == 0) return 0;
        if (n == 1) return a[0];
        long prev2 = 0;    // rob(i-2)
        long prev1 = a[0]; // rob(i-1)
        for (int i = 1; i < n; i++) {
            long cur = Math.max(prev1, prev2 + a[i]);
            prev2 = prev1;
            prev1 = cur;
        }
        return prev1;
    }

    public static int[] parseArray(String s) {
        s = s.replace("["," ").replace("]"," ").trim();
        if (s.isEmpty()) return new int[0];
        String[] parts = s.split("\\s*,\\s*");
        int[] a = new int[parts.length];
        for (int i = 0; i < parts.length; i++) a[i] = Integer.parseInt(parts[i].trim());
        return a;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine().trim();
        int[] a = parseArray(line);
        System.out.println(rob(a));
    }
}
