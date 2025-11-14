// Prime Number

import java.io.*;
import java.util.*;

public class Solution {
    public static boolean checkPrime(int n) {
        if(n <= 1) return false;
	if(n > 2 && n % 2 == 0) return false;
        for(int i = 2; i*i <= n; i++) {
            if(n % i == 0) return false;
        }
        return true;
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine());
        boolean res = checkPrime(num);
        if(res == true) System.out.println(num + " is a Prime Number !!!");
        else System.out.println(num + " is not a Prime Number !!!");
    }
}
