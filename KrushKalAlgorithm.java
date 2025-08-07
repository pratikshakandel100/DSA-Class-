import java.util.Arrays;

public class KrushKalAlgorithm {

    public static class Edge implements Comparable<Edge> {
        int u, v, w;

        Edge(int u, int v, int w) {
            this.u = u;
            this.v = v;
            this.w = w;
        }

        @Override
        public int compareTo(Edge o) {
            return this.w - o.w;
        }
    }

    int vertices;
    Edge[] edges;
    int edgeCount = 0;

    KrushKalAlgorithm(int vertices, int maxEdges) {
        this.vertices = vertices;
        edges = new Edge[maxEdges];
    }

    void addEdge(int u, int v, int w) {
        edges[edgeCount++] = new Edge(u, v, w);
    }

    void krushkal() {
        int[] parent = new int[vertices];
        int[] size = new int[vertices];
        for (int i = 0; i < vertices; i++) {
            parent[i] = -1;
            size[i] = 1; // initialize size to 1
        }

        Arrays.sort(edges, 0, edgeCount);

        int[][] mst = new int[vertices][vertices];
        int edgesTaken = 0;

        for (int i = 0; i < edgeCount && edgesTaken < vertices - 1; i++) {
            Edge e = edges[i];
            int uRoot = find(e.u, parent);
            int vRoot = find(e.v, parent);

            if (uRoot != vRoot) {
                mst[e.u][e.v] = e.w;
                mst[e.v][e.u] = e.w;
                union(uRoot, vRoot, parent, size);
                edgesTaken++;
            }
        }

        // Print MST or process mst array as needed
        System.out.println("Minimum Spanning Tree adjacency matrix:");
        for (int i = 0; i < vertices; i++) {
            for (int j = 0; j < vertices; j++) {
                System.out.print(mst[i][j] + " ");
            }
            System.out.println();
        }
    }

    int find(int u, int[] parent) {
        if (parent[u] == -1)
            return u;
        parent[u] = find(parent[u], parent); // path compression
        return parent[u];
    }

    void union(int uRoot, int vRoot, int[] parent, int[] size) {
        if (size[uRoot] > size[vRoot]) {
            parent[vRoot] = uRoot;
        } else if (size[uRoot] < size[vRoot]) {
            parent[uRoot] = vRoot;
        } else {
            parent[vRoot] = uRoot;
            size[uRoot]++;
        }
    }

    public static void main(String[] args) {
        KrushKalAlgorithm graph = new KrushKalAlgorithm(4, 5);
        graph.addEdge(0, 1, 10);
        graph.addEdge(0, 2, 6);
        graph.addEdge(0, 3, 5);
        graph.addEdge(1, 3, 15);
        graph.addEdge(2, 3, 4);

        graph.krushkal();
    }
}
