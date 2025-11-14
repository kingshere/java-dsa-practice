// Armstrong Number

import java.io.*;
import java.util.*;

public class Solution {
    public static boolean checkArm(int num) {
	String s = Integer.toString(num);
	int count = s.length(); 
        int temp = num;
        int sum = 0;
        while(temp > 0) {
            int digit = temp % 10;
            sum = sum + (int)Math.pow(digit, count);
            temp /= 10;
        }
        return sum == num;
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int num = Integer.parseInt(br.readLine());
        boolean res = checkArm(num);
        if(res == true) System.out.println(num + " is a Armstrong Number !!!");
        else System.out.println(num + " is not a Armstrong Number !!!");
    }
}
