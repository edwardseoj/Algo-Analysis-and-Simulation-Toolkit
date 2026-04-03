package kruskalprim;

import utility.ClearScreen;

import java.util.*;

public class KruskalAndPrim {
    /*
    * Input
    *   - number of vertices
    *   - weighted edges
    *       - valid vertex selection
    *       - auto sort (alphabetical or numerical)
    * Kruskal process
    * Prim process
    * output
    * */

    private int inputTotalVertices(Scanner sc){
        int totalVertices = 0;

        System.out.print("Enter number of vertices: "); // assume that vertices are autocompleted in order
        try{
            totalVertices = sc.nextInt();
        }catch (NumberFormatException e){
            System.out.println("Invalid input: " + e.getMessage());
        }

        return totalVertices;
    }

    private int inputVertex(Scanner sc, int vertexNum, int totalVertices){
        int vertex = 0;
        boolean repeatVertex = true;

        while(repeatVertex){
            System.out.print("\nEnter vertex [" + vertexNum + "]: ");
            vertex = sc.nextInt();

            if(vertex < 1 || vertex > totalVertices){
                System.out.println("Vertex out of bounds. Enter valid value");
                continue;
            }
            repeatVertex = false;
        }
        return vertex;
    }

    private boolean checkEdgeExist(int vertex1, int vertex2, List<Edge> temp){
        for(Edge e : temp){
            if((e.src == vertex1-1 && e.dest == vertex2-1) || (e.src == vertex2-1 && e.dest == vertex1-1)){
                ClearScreen.clearScreen();
                System.out.println("This edge already exists");
                return true;
            }
        }
        return false;
    }


    private List<Edge> createEdges(Scanner sc, int totalVertices){
        List<Edge> edges = new ArrayList<>();
        int vertex1 = 0, vertex2 = 0;
        boolean repeatInput = false;

        // start of user input
        System.out.println("Create edges");
        System.out.println("=====================");

        do{
            System.out.print("Valid Vertices: ");
            for(int i = 1; i < totalVertices + 1; i++){
                if(i != totalVertices)
                    System.out.print(i + ", ");
                else
                    System.out.print(i);
            }


            // get vertices and edge weight
            vertex1 = inputVertex(sc, 1, totalVertices);
            vertex2 = inputVertex(sc,2, totalVertices);
            System.out.print("Enter edge weight: ");
            int edgeWeight = sc.nextInt();


            // check if edge exist
            if(checkEdgeExist(vertex1, vertex2, edges)){
                continue;
            }

            // add edge
            edges.add(new Edge(vertex1-1, vertex2-1, edgeWeight));

            // repeat prompt
            System.out.print("Continue?: ");
            if(sc.next().equalsIgnoreCase("Y"))
                repeatInput = true;
            else
                repeatInput = false;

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
        for(Edge e : edges){
            g.adjMatrix[e.src][e.dest] = e.weight;
            g.adjMatrix[e.dest][e.src] = e.weight;
        }
        g.kruskalMST();
        g.primMST();
    }




}
