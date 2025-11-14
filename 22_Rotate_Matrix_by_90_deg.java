// Rotate Matrix by 90 deg

import java.io.*;
import java.util.*;

public class Solution {
    public static void transpose(int[][] mat) {
        for(int i = 0; i < mat.length; i++) {
            for(int j = i+1; j < mat[0].length; j++) {
                int temp = mat[i][j];
                mat[i][j] = mat[j][i];
                mat[j][i] = temp;
            }
        }
    }
    
    public static void rotateMatrix(int[][] mat) {
        transpose(mat);
        for(int col = 0; col < mat[0].length; col++) {
            int top = 0;
            int bottom = mat[0].length - 1;
            while(top < bottom) {
                int temp = mat[top][col];
                mat[top][col] = mat[bottom][col];
                mat[bottom][col] = temp;
                top++;
                bottom--;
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
        rotateMatrix(matrix);
        for(int i = 0; i < nums.size(); i++) {
            for(int j = 0; j < nums.get(0).size(); j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}
