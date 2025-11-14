// BFS

import java.io.*;
import java.util.*;

public class BFS {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] nm = br.readLine().trim().split("\\s+");
        int n = Integer.parseInt(nm[0]);
        int m = Integer.parseInt(nm[1]);

        ArrayList<ArrayList<Integer>> g = new ArrayList<>();
        for (int i = 0; i <= n; i++) g.add(new ArrayList<>());

        for (int i = 0; i < m; i++) {
            String[] parts = br.readLine().trim().split("\\s+");
            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);
            // weight ignored for BFS
            g.get(u).add(v);
            g.get(v).add(u); // treat as undirected (remove if directed)
        }

        String[] sd = br.readLine().trim().split("\\s+");
        int src = Integer.parseInt(sd[0]);
        int dest = Integer.parseInt(sd[1]);

        int[] parent = new int[n + 1];
        Arrays.fill(parent, -1);
        boolean[] vis = new boolean[n + 1];
        Queue<Integer> q = new ArrayDeque<>();
        vis[src] = true;
        parent[src] = -1;
        q.add(src);

        while (!q.isEmpty()) {
            int u = q.poll();
            if (u == dest) break;
            for (int v : g.get(u)) {
                if (!vis[v]) {
                    vis[v] = true;
                    parent[v] = u;
                    q.add(v);
                }
            }
        }

        if (!vis[dest]) {
            System.out.println("No path exists");
            return;
        }

        ArrayList<Integer> path = new ArrayList<>();
        for (int cur = dest; cur != -1; cur = parent[cur]) path.add(cur);
        Collections.reverse(path);

        // print path and number of edges as distance
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i + 1 < path.size()) System.out.print(" -> ");
        }
        System.out.println();
        System.out.println("Distance (edges): " + (path.size() - 1));
    }
}
