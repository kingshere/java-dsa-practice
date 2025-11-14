// First Non repeating characters

import java.io.*;
import java.util.*;

class Solution {
    public static char repeatChars(String str) {
        if(str.length() == 0) return '$';
        LinkedHashMap<Character, Integer> hash = new LinkedHashMap<>();
        char[] ch = str.toCharArray();
        for(char c : ch) {
            hash.put(c, hash.getOrDefault(c, 0)+1);
        }
        for(int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if(hash.get(c) == 1) return c;
        }
        return '$';
    }
    
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        char res = repeatChars(str);
        System.out.println(res);
    }
}
