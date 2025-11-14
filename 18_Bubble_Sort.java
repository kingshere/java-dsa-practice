// Bubble Sort

import java.io.*;
import java.util.*;

class Solution {
    public static void bubbleSort(int[] nums) {
        int n = nums.length;
        for(int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for(int j = 0; j < n - 1 - i; j++) {
                if(nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                    swapped = true;
                }
            }
            if(!swapped) break;
        }
    }
    
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] nums = new int[n];
        String input = br.readLine();
        input = input.replace("[", " ")
                     .replace("{", " ")
                     .replace("(", " ")
                     .replace(")", " ")
                     .replace("}", " ")
                     .replace("", " ");
        StringTokenizer st = new StringTokenizer(input, ", ");
        int index = 0;
        while(st.hasMoreTokens()) {
            String tok = st.nextToken().trim();
            if(tok.length() > 0) nums[index++] = Integer.parseInt(tok);
        }
        bubbleSort(nums);
        for(int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
