import java.util.ArrayList;

public class UW_AdjacencyList {
    public static class Edge {
        int src;
        int destination;
        int weight;

        Edge(int src, int destination, int weight) {
            this.src = src;
            this.destination = destination;
            this.weight = weight;
        }
    }

    public static void createGraph(ArrayList<Edge>[] Graph) {
        for (int i = 0; i < Graph.length; i++) {
            Graph[i] = new ArrayList<>();
        }
        Graph[0].add(new Edge(0, 2, 2));
        Graph[1].add(new Edge(1, 3, -1));
        Graph[2].add(new Edge(2, 1, 10));
        Graph[2].add(new Edge(2, 0, 2));
        Graph[3].add(new Edge(3, 2, -1));
        Graph[3].add(new Edge(3, 1, 10));
    }

    public static void main(String[] args) {
        int V = 4;
       ArrayList<Edge>[] Graph = new ArrayList[V];

        createGraph(Graph);

        // Print adjacency list
        for (int i = 0; i < Graph.length; i++) {
            System.out.print("Adjacency list of vertex " + i + ":");
            for (Edge e : Graph[i]) {
                System.out.print(" -> (dest: " + e.destination + ", weight: " + e.weight + ")");
            }
            System.out.println();
        }
    }
}
