// Power set (All subsets)

import java.io.*;
import java.util.*;

class Solution {
    public static ArrayList<ArrayList<Integer>> subset(int[] arr) {
        ArrayList<ArrayList<Integer>> res = new ArrayList<>();
        ArrayList<Integer> subs = new ArrayList<>();
        generateSubset(0, arr, subs, res);
        return res;
    }
    
    public static void generateSubset(int index, int[] arr, ArrayList<Integer> subs, ArrayList<ArrayList<Integer>> res) {
        if(index >= arr.length) {
            res.add(new ArrayList<>(subs));
            return;
        }
        
        subs.add(arr[index]);
        generateSubset(index+1, arr, subs, res);
        
        subs.remove(subs.size() - 1);
        generateSubset(index+1, arr, subs, res);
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
        ArrayList<ArrayList<Integer>> ans = subset(arr);
        System.out.println(ans);
    }
}
