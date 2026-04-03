package kruskalprim;

import java.util.Arrays;

public class Graph {
    int totalVertices, totalEdges;
    Edge[] edges;

    // Constructor
    public Graph(int V, int E) {
        this.totalVertices = V;
        this.totalEdges = E;
        edges = new Edge[E];
    }


    // utility functions
    int find(int[] parent, int i) {
        if (parent[i] == -1)
            return i;
        return find(parent, parent[i]);
    }
    void union(int[] parent, int x, int y) {
        int xset = find(parent, x);
        int yset = find(parent, y);
        parent[xset] = yset;
    }


    // main kruskal function
    void kruskalMST() {
        Edge[] result = new Edge[totalVertices - 1];
        int e = 0;
        int i = 0;
        int totalMST = 0;

        Arrays.sort(edges);

        int[] parent = new int[totalVertices];
        Arrays.fill(parent, -1);

        while (e < totalVertices - 1) {
            Edge next_edge = edges[i++];

            int x = find(parent, next_edge.src);
            int y = find(parent, next_edge.dest);

            if (x != y) {
                result[e++] = next_edge;
                union(parent, x, y);
            }
        }

        // output
        System.out.println("[Kruskal's Algo] Edges in the MST:");
        for (i = 0; i < e; ++i){
            System.out.println((result[i].src + 1) + " - "
                    + (result[i].dest + 1) + ": " + result[i].weight);
            totalMST += result[i].weight;
        }
        System.out.println("Total MST: " + totalMST);
    }
}
