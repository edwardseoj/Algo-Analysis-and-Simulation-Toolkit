package kruskalprim;

import utility.ClearScreen;
import java.util.*;

public class KruskalAndPrim {

    private int inputTotalVertices(Scanner sc){
        int totalVertices = 0;

        System.out.print("Enter number of vertices: ");
        try{
            totalVertices = sc.nextInt();
        }catch (Exception e){
            System.out.println("Invalid input.");
        }

        return totalVertices;
    }

    private int inputVertex(Scanner sc, int vertexNum, int totalVertices){
        int vertex;

        while(true){
            System.out.print("\nEnter vertex [" + vertexNum + "]: ");
            vertex = sc.nextInt();

            if(vertex < 1 || vertex > totalVertices){
                System.out.println("Vertex out of bounds. Enter valid value");
            } else {
                return vertex;
            }
        }
    }

    private int inputStartingVertex(Scanner sc, int totalVertices){
        int start;

        while(true){
            System.out.print("Enter starting vertex for Prim's: ");
            start = sc.nextInt();

            if(start < 1 || start > totalVertices){
                System.out.println("Invalid vertex. Try again.");
            } else {
                return start - 1; // 0-based
            }
        }
    }

    private boolean checkEdgeExist(int v1, int v2, List<Edge> temp){
        for(Edge e : temp){
            if((e.src == v1-1 && e.dest == v2-1) ||
                    (e.src == v2-1 && e.dest == v1-1)){
                ClearScreen.clearScreen();
                System.out.println("This edge already exists");
                return true;
            }
        }
        return false;
    }

    private List<Edge> createEdges(Scanner sc, int totalVertices){
        List<Edge> edges = new ArrayList<>();
        boolean repeatInput = false;

        System.out.println("Create edges");
        System.out.println("=====================");

        do{
            System.out.print("Valid Vertices: ");
            for(int i = 1; i <= totalVertices; i++){
                System.out.print(i + (i < totalVertices ? ", " : "\n"));
            }

            int v1 = inputVertex(sc, 1, totalVertices);
            int v2 = inputVertex(sc, 2, totalVertices);

            System.out.print("Enter edge weight: ");
            int weight = sc.nextInt();

            if(checkEdgeExist(v1, v2, edges)){
                continue;
            }

            edges.add(new Edge(v1-1, v2-1, weight));

            System.out.print("Continue? (Y/N): ");
            repeatInput = sc.next().equalsIgnoreCase("Y");

            ClearScreen.clearScreen();
        } while(repeatInput);

        return edges;
    }

    public void kruskalAndPrimAlgo(Scanner sc){
        int totalVertices = inputTotalVertices(sc);
        ClearScreen.clearScreen();

        List<Edge> edges = createEdges(sc, totalVertices);

        if(edges.size() < totalVertices - 1){
            System.out.println("Not enough edges to form a spanning tree.");
            return;
        }

        Graph g = new Graph(totalVertices, edges.size());
        g.edges = edges.toArray(new Edge[0]);

        int startVertex = inputStartingVertex(sc, totalVertices);

        ClearScreen.clearScreen();

        g.kruskalMST();
        System.out.println();
        g.primMST(startVertex);
    }
}