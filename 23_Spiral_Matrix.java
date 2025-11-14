// Spiral Matrix

import java.io.*;
import java.util.*;

public class Solution {
    public static void spiralPrint(int[][] mat) {
        for(int i = 0; i < mat.length; i++) {
            if(i % 2 != 0) {
                for(int j = mat[0].length-1; j >= 0 ; j--) {
                    System.out.print(mat[i][j] + " ");
                }
            } else {
                for(int j = 0; j < mat[0].length; j++) {
                    System.out.print(mat[i][j] + " ");
                }
            }
        }
    }
    
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        ArrayList<ArrayList<Integer>> nums = new ArrayList<>();
        String input = br.readLine();
        input = input.replace("[[", "[")
                     .replace("]]", "] ")
                     .replace("],[", "] [")
                     .replace("{", " ")
                     .replace("}", " ")
                     .replace("(", " ")
                     .replace(")", " ");
        StringTokenizer rowTokenizer = new StringTokenizer(input, "[]");
        while(rowTokenizer.hasMoreTokens()) {
            String row = rowTokenizer.nextToken().trim();
            if(row.isEmpty()) continue;
            ArrayList<Integer> temp = new ArrayList<>();
            StringTokenizer colTokenizer = new StringTokenizer(row, ",");
            while(colTokenizer.hasMoreTokens()) {
                temp.add(Integer.parseInt(colTokenizer.nextToken().trim()));
            }
            nums.add(temp);
        }
        int[][] matrix = new int[nums.size()][nums.get(0).size()];
        for(int i = 0; i < nums.size(); i++) {
            for(int j = 0; j < nums.get(0).size(); j++) {
                matrix[i][j] = nums.get(i).get(j);
            }
        }
        spiralPrint(matrix);
    }
}
