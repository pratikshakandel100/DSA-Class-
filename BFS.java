import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BFS {
   
    public static class Edge {
        int src;
        int dest;

        Edge(int src, int dest) {
            this.src = src;
            this.dest = dest;
        }
    }

    
    public static void createG(ArrayList<Edge>[] G) {
        for (int i = 0; i < G.length; i++) {
            G[i] = new ArrayList<>();
        }
        G[0].add(new Edge(0, 1));

        G[1].add(new Edge(1, 0));
        G[1].add(new Edge(1, 3));

        G[2].add(new Edge(2, 0));
        G[2].add(new Edge(2, 4));

        G[3].add(new Edge(3, 1));
        G[3].add(new Edge(3, 4));
        G[3].add(new Edge(3, 5));

        G[4].add(new Edge(4, 2));
        G[4].add(new Edge(4, 3));
        G[4].add(new Edge(4, 5));

        G[5].add(new Edge(5, 3));
        G[5].add(new Edge(5, 4));
        G[5].add(new Edge(5, 6));

        G[6].add(new Edge(6, 5));
    }

    
    public static void BFS(ArrayList<Edge>[] G, int V) {
        Queue<Integer> q = new LinkedList<>();
        boolean visit[] = new boolean[V];

        q.add(0); 

        while (!q.isEmpty()) {
            int curr = q.poll();// poll le queue ko first element dinxa and delete garxa
            if (!visit[curr]) {
                System.out.print(curr + " ");
                visit[curr] = true;

                for (int i = 0; i < G[curr].size(); i++) {
                    Edge e = G[curr].get(i);
                    if (!visit[e.dest]) {
                        q.add(e.dest);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        int V = 7;
        @SuppressWarnings("unchecked")
        ArrayList<Edge>[] G = new ArrayList[V];

        createG(G);
        System.out.print("BFS Traversal: ");
        BFS(G, V);
    }
}
