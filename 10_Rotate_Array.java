// Rotate Array

import java.io.*;
import java.util.*;

public class Solution {
    public static void rotateArray(ArrayList<Integer> nums, int k) {
        Collections.rotate(nums, k);
        return;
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
        rotateArray(nums,k);
        System.out.println(nums);
    }
}

Using Collections (for array)

import java.io.*;
import java.util.*;

public class Solution {
    public static void rotateArray(int[] arr, int k) {
        Collections.rotate(Arrays.asList(arr), k);
        return;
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
        rotateArray(arr,k);
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}


Manual Method

import java.io.*;
import java.util.*;

public class Solution {
    public static void reverse(int[] arr, int l, int r) {
        while(l < r) {
            int temp = arr[l];
            arr[l] = arr[r];
            arr[r] = temp;
            l++;
            r--;
        }
    }
    
    
    public static void rotateArray(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        reverse(arr, 0, n-1);
        reverse(arr, 0, k-1);
        reverse(arr, k, n-1);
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
        rotateArray(arr,k);
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
