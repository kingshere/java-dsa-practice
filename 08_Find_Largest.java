// Find Largest

import java.io.*;
import java.util.*;

public class Solution {
    public static int largest(ArrayList<Integer> nums) {
        if(nums.size() == 0) return Integer.MAX_VALUE;
        if(nums.size() == 1) return nums.get(0);
        int maxi = Integer.MIN_VALUE;
        for(int i = 0; i < nums.size(); i++) {
            maxi = Math.max(maxi, nums.get(i));
        }
        return maxi;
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
        int res = largest(nums);
        System.out.println(res);
    }
}
