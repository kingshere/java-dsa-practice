// Factorial

import java.io.*;
import java.util.*;

public class Solution {
    public static int fact(int n) { 
        if(n == 0) return 1;
        if(n == 1) return 1;
        return n * fact(n - 1);
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine());
        int res = fact(num);
        System.out.println(res);
    }
}
