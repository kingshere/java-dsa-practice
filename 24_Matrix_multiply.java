// Matrix multiply

import java.io.*;
import java.util.*;

class Solution {
    public static int[][] matMul(int[][] mat1, int[][] mat2) {
        int r1 = mat1.length;
        int c1 = mat1[0].length;
        int r2 = mat2.length;
        int c2 = mat2[0].length;
        if(c1 != r2) return new int[][]{{-1, -1, -1, -1}};
        int[][] res = new int[r1][c2];
        for(int i = 0; i < r1; i++) {
            for(int j = 0; j < c2; j++) {
                for(int k = 0; k < c1; k++) {
                    res[i][j] += mat1[i][k] * mat2[k][j];
                }
            }
        }
        return res;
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
        

        ArrayList<ArrayList<Integer>> nums2 = new ArrayList<>();
        String input2 = br.readLine();
        input2 = input2.replace("[[", "[")
                     .replace("]]", "] ")
                     .replace("],[", "] [")
                     .replace("{", " ")
                     .replace("}", " ")
                     .replace("(", " ")
                     .replace(")", " ");
        StringTokenizer row2Tokenizer = new StringTokenizer(input2, "[]");
        while(row2Tokenizer.hasMoreTokens()) {
            String row2 = row2Tokenizer.nextToken().trim();
            if(row2.isEmpty()) continue;
            ArrayList<Integer> temp = new ArrayList<>();
            StringTokenizer col2Tokenizer = new StringTokenizer(row2, ",");
            while(col2Tokenizer.hasMoreTokens()) {
                temp.add(Integer.parseInt(col2Tokenizer.nextToken().trim()));
            }
            nums2.add(temp);
        }
        int[][] matrix2 = new int[nums.size()][nums.get(0).size()];
        for(int i = 0; i < nums2.size(); i++) {
            for(int j = 0; j < nums2.get(0).size(); j++) {
                matrix2[i][j] = nums2.get(i).get(j);
            }
        }
        
        int[][] matrix3 = matMul(matrix, matrix2);
        for(int i = 0; i < matrix3.length; i++) {
            for(int j = 0; j < matrix3[0].length; j++) {
                System.out.print(matrix3[i][j] + " ");
            }
            System.out.println();
        }
    }
}
