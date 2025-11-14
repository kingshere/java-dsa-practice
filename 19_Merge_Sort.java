// Merge Sort

import java.io.*;
import java.util.*;

class Solution {
    public static void mergeSort(int[] nums) {
        int n = nums.length;
        if(n < 2) return;
        int mid = n / 2;
        int[] left = Arrays.copyOfRange(nums, 0, mid);
        int[] right = Arrays.copyOfRange(nums, mid, n);
        mergeSort(left);
        mergeSort(right);
        merge(left, right, nums);
    }
    
    public static void merge(int[] L, int[] R, int[] nums) {
        int i = 0;
        int j = 0;
        int k = 0;
        while(i < L.length && j < R.length) {
            if(L[i] < R[j]) nums[k++] = L[i++];
            else nums[k++] = R[j++];
        }
        while(i < L.length) nums[k++] = L[i++];
        while(j < R.length) nums[k++] = R[j++];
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
                     .replace("]", " ");
        StringTokenizer st = new StringTokenizer(input, ", ");
        int index = 0;
        while(st.hasMoreTokens()) {
            String tok = st.nextToken().trim();
            if(tok.length() > 0) nums[index++] = Integer.parseInt(tok);
        }
        mergeSort(nums);
        for(int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");
        }
    }
}
