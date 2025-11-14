// Next Greater Element

import java.io.*;
import java.util.*;

public class Solution {
    public static int[] nextGreater(int[] a) {
        int n = a.length;
        int[] ans = new int[n];
        Arrays.fill(ans, -1);
        Stack<Integer> st = new Stack<>(); // store indices
        for (int i = 0; i < n; i++) {
            while (!st.isEmpty() && a[i] > a[st.peek()]) {
                ans[st.pop()] = a[i];
            }
            st.push(i);
        }
        return ans;
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[] a = Arrays.stream(br.readLine().replaceAll("[\\[\\]]","").split(","))
                       .filter(s->!s.isEmpty()).mapToInt(Integer::parseInt).toArray();
        int[] res = nextGreater(a);
        System.out.println(Arrays.toString(res));
    }
}
