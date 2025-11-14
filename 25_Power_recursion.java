// Power (recursion)

import java.io.*;
import java.util.*;

class Solution {
    public static long pow(int base, int exp) {
        if(exp == 0) return 1;
        return base * pow(base, exp-1);
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine());
        int exp = Integer.parseInt(br.readLine());
        long res = pow(num, exp);
        System.out.print(res);
    }
}
