// Sort 2D matrix

import java.io.*;
import java.util.*;

public class Solution {
    public static int[][] sortMatrix(int[][] mat) {
        int r = mat.length, c = mat[0].length;
        int[] flat = new int[r * c];
        int idx = 0;
        for (int[] row : mat)
            for (int x : row)
                flat[idx++] = x;
        Arrays.sort(flat);

        idx = 0;
        for (int i = 0; i < r; i++)
            for (int j = 0; j < c; j++)
                mat[i][j] = flat[idx++];

        return mat;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[][] matrix = readMatrix(br);
        matrix = sortMatrix(matrix);
        for (int[] row : matrix) {
            for (int x : row) System.out.print(x + " ");
            System.out.println();
        }
    }

    // parser reused from above
    public static int[][] readMatrix(BufferedReader br) throws IOException {
        String input = br.readLine();
        input = input.replace("[[", "[")
                     .replace("]]", "] ")
                     .replace("],[", "] [")
                     .replace("{", " ")
                     .replace("}", " ")
                     .replace("(", " ")
                     .replace(")", " ");
        StringTokenizer rowTokenizer = new StringTokenizer(input, "[]");
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        while(rowTokenizer.hasMoreTokens()) {
            String row = rowTokenizer.nextToken().trim();
            if(row.isEmpty()) continue;
            ArrayList<Integer> temp = new ArrayList<>();
            StringTokenizer colTokenizer = new StringTokenizer(row, ",");
            while(colTokenizer.hasMoreTokens()) {
                temp.add(Integer.parseInt(colTokenizer.nextToken().trim()));
            }
            list.add(temp);
        }

        int[][] matrix = new int[list.size()][list.get(0).size()];
        for (int i = 0; i < list.size(); i++) {
            for (int j = 0; j < list.get(0).size(); j++) {
                matrix[i][j] = list.get(i).get(j);
            }
        }
        return matrix;
    }
}
