// Bellman Ford

import java.io.*;
import java.util.*;

public class BellmanFord {
    static class Edge { int u, v, w; Edge(int u,int v,int w){this.u=u;this.v=v;this.w=w;} }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] nm = br.readLine().trim().split("\\s+");
        int n = Integer.parseInt(nm[0]);
        int m = Integer.parseInt(nm[1]);

        ArrayList<Edge> edges = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            String[] parts = br.readLine().trim().split("\\s+");
            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);
            int w = Integer.parseInt(parts[2]);
            edges.add(new Edge(u, v, w)); // directed edge u->v
        }

        String[] sd = br.readLine().trim().split("\\s+");
        int src = Integer.parseInt(sd[0]);
        int dest = Integer.parseInt(sd[1]);

        final long INF = Long.MAX_VALUE / 4;
        long[] dist = new long[n + 1];
        int[] parent = new int[n + 1];
        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);
        dist[src] = 0;

        // relax edges n-1 times
        for (int i = 1; i <= n - 1; i++) {
            boolean changed = false;
            for (Edge e : edges) {
                if (dist[e.u] != INF && dist[e.u] + e.w < dist[e.v]) {
                    dist[e.v] = dist[e.u] + e.w;
                    parent[e.v] = e.u;
                    changed = true;
                }
            }
            if (!changed) break;
        }

        // check for negative cycle reachable from src
        boolean negCycle = false;
        for (Edge e : edges) {
            if (dist[e.u] != INF && dist[e.u] + e.w < dist[e.v]) {
                negCycle = true;
                break;
            }
        }

        if (negCycle) {
            System.out.println("Negative cycle detected (reachable from source).");
            return;
        }

        if (dist[dest] == INF) {
            System.out.println("No path exists");
            return;
        }

        // reconstruct path
        ArrayList<Integer> path = new ArrayList<>();
        for (int cur = dest; cur != -1; cur = parent[cur]) path.add(cur);
        Collections.reverse(path);

        // print path and total distance
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i + 1 < path.size()) System.out.print(" -> ");
        }
        System.out.println();
        System.out.println("Total Distance: " + dist[dest]);
    }
}
