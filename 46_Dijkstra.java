// Dijkstra

import java.io.*;
import java.util.*;

public class Solution {
    static class Pair {
        int node, dist;
        Pair(int n, int d) { node = n; dist = d; }
    }

    public static void dijkstra(ArrayList<ArrayList<int[]>> graph, int n, int src, int dest) {
        int[] dist = new int[n + 1];
        int[] parent = new int[n + 1];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(parent, -1);
        dist[src] = 0;

        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.dist - b.dist);
        pq.add(new Pair(src, 0));

        while (!pq.isEmpty()) {
            Pair cur = pq.poll();
            int node = cur.node;
            int d = cur.dist;
            if (d > dist[node]) continue;

            for (int[] edge : graph.get(node)) {
                int nei = edge[0], w = edge[1];
                if (dist[node] + w < dist[nei]) {
                    dist[nei] = dist[node] + w;
                    parent[nei] = node;
                    pq.add(new Pair(nei, dist[nei]));
                }
            }
        }

        // print path
        if (dist[dest] == Integer.MAX_VALUE) {
            System.out.println("No path exists");
            return;
        }

        ArrayList<Integer> path = new ArrayList<>();
        for (int at = dest; at != -1; at = parent[at]) path.add(at);
        Collections.reverse(path);

        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i));
            if (i != path.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
        System.out.println("Total Distance: " + dist[dest]);
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] nm = br.readLine().trim().split("\\s+");
        int n = Integer.parseInt(nm[0]);
        int m = Integer.parseInt(nm[1]);

        ArrayList<ArrayList<int[]>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) graph.add(new ArrayList<>());

        for (int i = 0; i < m; i++) {
            String[] parts = br.readLine().trim().split("\\s+");
            int u = Integer.parseInt(parts[0]);
            int v = Integer.parseInt(parts[1]);
            int w = Integer.parseInt(parts[2]);
            graph.get(u).add(new int[]{v, w});
            graph.get(v).add(new int[]{u, w}); // undirected
        }

        String[] sd = br.readLine().trim().split("\\s+");
        int src = Integer.parseInt(sd[0]);
        int dest = Integer.parseInt(sd[1]);

        dijkstra(graph, n, src, dest);
    }
}
