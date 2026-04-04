package kruskalprim;

import java.util.Arrays;

public class Graph {
    int totalVertices, totalEdges;
    Edge[] edges;

    public Graph(int V, int E) {
        this.totalVertices = V;
        this.totalEdges = E;
        edges = new Edge[E];
    }

    // ===== UNION-FIND (KRUSKAL) =====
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

    // ===== KRUSKAL =====
    void kruskalMST() {
        Edge[] result = new Edge[totalVertices - 1];
        int e = 0, i = 0, totalMST = 0;

        Arrays.sort(edges);

        int[] parent = new int[totalVertices];
        Arrays.fill(parent, -1);

        while (e < totalVertices - 1 && i < totalEdges) {
            Edge next = edges[i++];

            int x = find(parent, next.src);
            int y = find(parent, next.dest);

            if (x != y) {
                result[e++] = next;
                union(parent, x, y);
            }
        }

        System.out.println("[Kruskal's Algo] MST:");
        for (i = 0; i < e; i++) {
            System.out.println((result[i].src + 1) + " - "
                    + (result[i].dest + 1) + ": " + result[i].weight);
            totalMST += result[i].weight;
        }
        System.out.println("Total MST: " + totalMST);
    }

    // ===== PRIM (UPGRADED CLEAN VERSION) =====
    void primMST(int start) {
        boolean[] visited = new boolean[totalVertices];
        visited[start] = true;

        Edge[] result = new Edge[totalVertices - 1];
        int edgeCount = 0;
        int totalMST = 0;

        while (edgeCount < totalVertices - 1) {
            int minWeight = Integer.MAX_VALUE;
            int from = -1, to = -1;

            for (Edge e : edges) {

                // case 1: src visited → dest not
                if (visited[e.src] && !visited[e.dest] && e.weight < minWeight) {
                    minWeight = e.weight;
                    from = e.src;
                    to = e.dest;
                }

                // case 2: dest visited → src not
                if (visited[e.dest] && !visited[e.src] && e.weight < minWeight) {
                    minWeight = e.weight;
                    from = e.dest;
                    to = e.src;
                }
            }

            if (to == -1) {
                System.out.println("Graph is not connected.");
                return;
            }

            visited[to] = true;
            result[edgeCount++] = new Edge(from, to, minWeight);
            totalMST += minWeight;
        }

        System.out.println("[Prim's Algo] MST:");
        for (int i = 0; i < edgeCount; i++) {
            System.out.println((result[i].src + 1) + " - "
                    + (result[i].dest + 1) + ": " + result[i].weight);
        }
        System.out.println("Total MST: " + totalMST);
    }
}