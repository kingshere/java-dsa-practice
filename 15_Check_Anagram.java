// Check Anagram

import java.io.*;
import java.util.*;

class Solution {
    public static boolean checkAnagram(String s, String t) {
        if(s.length() != t.length()) return false;
        char[] str1 = s.toCharArray();
        char[] str2 = t.toCharArray();
        Arrays.sort(str1);
        Arrays.sort(str2);
        return Arrays.equals(str1, str2);
    }
    
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        String t = br.readLine();
        boolean res = checkAnagram(s,t);
        if(res == true) System.out.println(s + " and " + t + " are Anagrams !!!");
        else System.out.println(s + " and " + t + " are not Anagrams");
    }
}
