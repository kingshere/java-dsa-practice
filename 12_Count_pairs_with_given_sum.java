// Count pairs with given sum

import java.io.*;
import java.util.*;

class Solution {
    public static int countPairs(int[] arr, int sum) {
        if(arr.length == 0) return 0;
        int l = 0;
        int r = arr.length - 1;
        int count = 0;
        Arrays.sort(arr);
        while(l < r) {
            if(sum == (arr[l] + arr[r])) {
                count++;
                l++;
                r--;
            }
            else if(sum > (arr[l] + arr[r])) l++;
            else r--;
        }
        return count;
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
        int k = Integer.parseInt(br.readLine());
        int[] arr = new int[nums.size()];
        int index = 0;
        for(int n : nums) arr[index++] = n;
        int res = countPairs(arr, k);
        System.out.println(res);
    }
}
