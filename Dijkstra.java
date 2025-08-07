import java.util.*;

public class Dijkstra {
    static class Edgee {
        int src;
        int dest;
        int wt;

        Edgee(int src, int dest, int wt) {
            this.src = src;
            this.dest = dest;
            this.wt = wt;
        }
    }

    public static class Pair implements Comparable<Pair> {
        int node;
        int dist;

        public Pair(int n, int d) {
            this.node = n;
            this.dist = d;
        }

        @Override
        public int compareTo(Pair p2) {
            return this.dist - p2.dist; // ascending order by distance
        }
    }

    // Create graph
    public static void CG(ArrayList<Edgee> G[]) {
        for (int i = 0; i < G.length; i++) {
            G[i] = new ArrayList<Edgee>();
        }
        G[0].add(new Edgee(0, 1, 2));
        G[0].add(new Edgee(0, 2, 4));
        G[1].add(new Edgee(1, 2, 1));
        G[1].add(new Edgee(1, 3, 7));
        G[2].add(new Edgee(2, 4, 3));
        G[4].add(new Edgee(4, 3, 2));
        G[3].add(new Edgee(3, 5, 1));
    }

    // Dijkstra's algorithm
    public static void D(ArrayList<Edgee>[] g, int src, int V) {
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        int dist[] = new int[V];

        for (int i = 0; i < V; i++) {
            dist[i] = Integer.MAX_VALUE;
        }

        dist[src] = 0;
        boolean vis[] = new boolean[V];
        pq.add(new Pair(src, 0));

        while (!pq.isEmpty()) {
            Pair curr = pq.remove();

            if (!vis[curr.node]) {
                vis[curr.node] = true;

                for (int i = 0; i < g[curr.node].size(); i++) {
                    Edgee e = g[curr.node].get(i);
                    int u = e.src;
                    int v = e.dest;

                    if (dist[u] + e.wt < dist[v]) {
                        dist[v] = dist[u] + e.wt;
                        pq.add(new Pair(v, dist[v]));
                    }
                }
            }
        }

        // Print shortest distances
        System.out.println("Shortest distances from source " + src + ":");
        for (int i = 0; i < V; i++) {
            System.out.println("To " + i + " = " + dist[i]);
        }
    }

    public static void main(String[] args) {
        int V = 6;
        ArrayList<Edgee>[] g = new ArrayList[V];
        CG(g);

        int src = 0;
        D(g, src, V);
    }
}
