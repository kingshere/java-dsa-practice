// Binary Search

import java.io.*;
import java.util.*;

public class Solution {
    public static int binarySearch(ArrayList<Integer> nums, int target) {
        Collections.sort(nums);
        int l = 0;
        int r = nums.size() - 1;
        while(l <= r) {
            int mid = l + (r-l)/2;
            if(nums.get(mid) == target) return mid;
            if(nums.get(mid) < target) l = mid + 1;
            else r = mid - 1;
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
        int res = binarySearch(nums, target);
        if(res == -1) System.out.println(target + " is not found in the array !!!");
        else System.out.println(target + " is found in the array in " + res);
    }
}
