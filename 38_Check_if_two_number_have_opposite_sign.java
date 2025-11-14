// Check if two number have opposite sign

import java.io.*;
public class Solution {
    public static boolean oppositeSigns(int a, int b) {
        return (a ^ b) < 0;
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] parts = br.readLine().trim().split(" ");
        int a = Integer.parseInt(parts[0]);
        int b = Integer.parseInt(parts[1]);
        if (oppositeSigns(a, b))
            System.out.println("Opposite Signs");
        else
            System.out.println("Same Sign");
    }
}
