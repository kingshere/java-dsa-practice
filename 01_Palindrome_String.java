// Palindrome String

import java.io.*;
import java.util.*;

public class Solution {
    public static boolean checkPali(String str) {
        char[] ch = str.toLowerCase().toCharArray();
        int start = 0;
        int end = ch.length - 1;
        while(start < end) {
            char temp = ch[start];
            ch[start] = ch[end];
            ch[end] = temp;
            start++;
            end--;
        }
        char[] s = str.toLowerCase().toCharArray();
        return Arrays.equals(s, ch);
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        boolean res = checkPali(str);
        if(res == true) System.out.println(str + " is a Palindrome String !!!");
        else System.out.println(str + " is not a Palindrome String !!!");
    }
}
