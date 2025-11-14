// Longest Substring without repeating characters

import java.io.*;
import java.util.*;

class Solution {
    public static int lc(String str) {
        if(str.length() == 0) return 0;
        int maxLen = 0;
        int start = 0;
        int end = 0;
        HashSet<Character> set = new HashSet<>();
        StringBuilder sb = new StringBuilder();
        while(start <= str.length()-1) {
            if(!set.contains(str.charAt(end))) {
                sb.append(str.charAt(end));
                set.add(str.charAt(end));
                end++;
            }
            
            if(end > str.length()-1 || set.contains(str.charAt(end))) {
                start++;
                end = start;
                int len = sb.length();
                if(len > maxLen) {
                    maxLen = len;
                }
                set.clear();
                sb = new StringBuilder();
            }
        }
        return maxLen;
    }
    
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        int res = lc(str);
        System.out.println(res);
    }
}
