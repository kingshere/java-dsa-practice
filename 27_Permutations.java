// Permutations

import java.io.*;
import java.util.*;

class Solution {
    public static void permute(int[] arr, boolean[] used, ArrayList<Integer> curr, ArrayList<ArrayList<Integer>> out) {
        if(curr.size() == arr.length) {
            out.add(new ArrayList<>(curr));
            return;
        }
        for(int i = 0; i < arr.length; i++) {
            if(used[i]) continue;
            used[i] = true;
            curr.add(arr[i]);
            permute(arr, used, curr, out);
            curr.remove(curr.size() - 1);
            used[i] = false;
        }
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
        ArrayList<ArrayList<Integer>> out = new ArrayList<>();
        permute(arr, new boolean[arr.length], new ArrayList<>(), out);
        System.out.println(out);
    }
}
