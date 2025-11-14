// Check if a number is a power of

import java.io.*;
public class Solution {
    public static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        if (isPowerOfTwo(n))
            System.out.println(n + " is a Power of 2");
        else
            System.out.println(n + " is NOT a Power of 2");
    }
}
