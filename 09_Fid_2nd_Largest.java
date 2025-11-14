// Fid 2nd Largest

import java.io.*;
import java.util.*;

public class Solution {
    public static int secondLargest(ArrayList<Integer> nums) {
        if(nums.size() < 2) return Integer.MAX_VALUE;
        int maxi = nums.get(0);
        int smaxi = nums.get(0);
        for(int i = 0; i < nums.size(); i++) {
            if(nums.get(i) >= maxi) {
                smaxi = maxi;
                maxi = nums.get(i);
            }
        }
        return smaxi;
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        ArrayList<Integer> nums = new ArrayList<>();
        String input = br.readLine();
        input = input.replace("[", " ")
                     .replace("{", " ")
                     .replace("(", " ")
                     .replace(")", " ")
                     .replace("}", " ")
                     .replace("]", " ");
        StringTokenizer st = new StringTokenizer(input, ", ");
        while(st.hasMoreTokens()) {
            String tok = st.nextToken().trim();
            if(tok.length() > 0) nums.add(Integer.parseInt(tok));
        }
        int res = secondLargest(nums);
        System.out.println(res);
    }
}
