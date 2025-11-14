// Fibonacci

import java.io.*;
import java.util.*;

public class Solution {
    public static void fib(int n) {
        int num1 = 0;
        int num2 = 1;
        for(int i = 0; i < n; i++) {
            System.out.print(num1 + " ");
            int num3 = num1 + num2;
            num1 = num2;
            num2 = num3;
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine());
        fib(num);
    }
}
