// Missing Number

import java.io.*;
import java.util.*;

class Solution {
    public static int missingNo(int[] arr) {
        Arrays.sort(arr);
        int n = arr.length + 1;
        int curSum = n * (n+1) / 2;
        int sum = 0;
        for(int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        return curSum - sum;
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
        int[] arr = new int[nums.size()];
        int index = 0;
        for(int n : nums) arr[index++] = n;
        int res = missingNo(arr);
        System.out.println(res);
    }
}
