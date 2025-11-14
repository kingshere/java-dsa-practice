// Reverse words in a String

import java.io.*;
import java.util.*;

class Solution {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String str = br.readLine();
        StringTokenizer st = new StringTokenizer(str, " ");
        ArrayList<String> words = new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        while(st.hasMoreTokens()) {
            words.add(st.nextToken());
        }
        Collections.reverse(words);
        for(String s : words) sb.append(s).append(" ");
        System.out.println(sb.toString().trim());
    }
}
