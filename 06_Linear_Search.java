// Linear Search

import java.io.*;
import java.util.*;

public class Solution {
    public static int linearSearch(ArrayList<Integer> nums, int target) {
        for(int i = 0; i < nums.size(); i++) {
            if(nums.get(i) == target) return i;
        }
        return -1;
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
        int target = Integer.parseInt(br.readLine());
        int res = linearSearch(nums, target);
        if(res == -1) System.out.println(target + " is not found in the array !!!");
        else System.out.println(target + " is found in the array in " + res);
    }
}
