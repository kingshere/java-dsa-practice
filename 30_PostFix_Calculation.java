// PostFix Calculation

import java.io.*;
import java.util.*;

public class Solution {
    public static long evalRPN(String[] tokens) {
        Stack<Long> st = new Stack<>();
        for (String t : tokens) {
            if ("+-*/".contains(t) && t.length()==1) {
                long b = st.pop(), a = st.pop();
                switch (t) {
                    case "+": st.push(a+b); break;
                    case "-": st.push(a-b); break;
                    case "*": st.push(a*b); break;
                    case "/": st.push(a/b); break; // integer division
                }
            } else st.push(Long.parseLong(t));
        }
        return st.pop();
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine().trim(); // e.g. "2 1 + 3 *"
        String[] tokens = line.split("\\s+");
        System.out.println(evalRPN(tokens));
    }
}
