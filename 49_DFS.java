// DFS

import java.io.*;
import java.util.*;

public class DFS {
    static ArrayList<ArrayList<Integer>> g;
    static boolean[] vis;
    static int[] parent;
    static ArrayList<Integer> traversal;

    static boolean dfsFind(int u, int dest) {
        vis[u] = true;
        traversal.add(u);
        if (u == dest) return true;
        for (int v : g.get(u)) {
            if (!vis[v]) {
                parent[v] = u;
                if (dfsFind(v, dest)) return true;
            }
        }
        return false;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] nm = br.readLine().trim().split("\\s+");
        int n = Integer.parseInt(nm[0]);
        int m = Integer.parseInt(nm[1]);

        g = new ArrayList<>();
        for (int i = 0; i <= n; i++) g.add(new ArrayList<>());

        for (int i = 0; i < m; i++) {
            String[] parts = br.readLine().trim().split("\\s+");
            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);
            // weight ignored for DFS
            g.get(u).add(v);
            g.get(v).add(u); // undirected - remove if directed
        }

        String[] sd = br.readLine().trim().split("\\s+");
        int src = Integer.parseInt(sd[0]);
        int dest = Integer.parseInt(sd[1]);

        vis = new boolean[n + 1];
        parent = new int[n + 1];
        Arrays.fill(parent, -1);
        traversal = new ArrayList<>();

        boolean found = dfsFind(src, dest);

        // Print full DFS traversal (in the order nodes were first visited)
        System.out.print("DFS Traversal from " + src + ": ");
        for (int i = 0; i < traversal.size(); i++) {
            System.out.print(traversal.get(i));
            if (i + 1 < traversal.size()) System.out.print(" ");
        }
        System.out.println();

        if (!found) {
            System.out.println("Destination not reachable from source.");
            return;
        }

        ArrayList<Integer> path = new ArrayList<>();
        for (int cur = dest; cur != -1; cur = parent[cur]) path.add(cur);
        Collections.reverse(path);

        // print path
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i + 1 < path.size()) System.out.print(" -> ");
        }
        System.out.println();
    }
}
