// Fractional KnapSack

import java.io.*;
import java.util.*;

public class Solution {
    static class Item {
        double value;
        double weight;
        double ratio;
        Item(double v, double w) { value = v; weight = w; ratio = v / w; }
    }

    public static double fractionalKnapsack(Item[] items, double W) {
        Arrays.sort(items, (a,b) -> Double.compare(b.ratio, a.ratio)); // descending ratio
        double totalValue = 0.0;
        double remaining = W;
        for (Item it : items) {
            if (remaining <= 0) break;
            if (it.weight <= remaining) {
                totalValue += it.value;
                remaining -= it.weight;
            } else {
                double frac = remaining / it.weight;
                totalValue += it.value * frac;
                remaining = 0;
            }
        }
        return totalValue;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        double W = Double.parseDouble(br.readLine().trim());
        Item[] items = new Item[n];
        for (int i = 0; i < n; i++) {
            String[] p = br.readLine().trim().split("\\s+");
            double v = Double.parseDouble(p[0]);
            double w = Double.parseDouble(p[1]);
            items[i] = new Item(v, w);
        }
        double ans = fractionalKnapsack(items, W);
        // print with 6 decimal precision
        System.out.printf("%.6f%n", ans);
    }
}
