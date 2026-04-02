import utility.ClearScreen;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;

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


    void kruskalAndPrimAlgo(Scanner sc){
        int vertices;
        System.out.print("Enter number of vertices: "); // assume that vertices are autocompleted in order
        vertices = sc.nextInt();

        ClearScreen.clearScreen();

        System.out.println("Create edges");
        System.out.println("=====================");

        String combinedVertex;
        LinkedHashMap<String, Integer> weightedEdges = new LinkedHashMap<>();
        boolean repeatInput = false;
        int index;


        // input loop
        do{
            System.out.print("Valid Vertices: ");
            for(int i = 1; i < vertices + 1; i++){
                if(i != vertices)
                    System.out.print(i + ", ");
                else
                    System.out.println(i);
            }

            int vertex1 = 0, vertex2 = 0;
            index = 1;


            //input and validation
            boolean repeatVertex = true;
            while(repeatVertex){
                System.out.print("\nEnter vertex [1]: ");
                vertex1 = sc.nextInt();
                if(vertex1 < 1 || vertex1 > vertices){
                    System.out.println("Vertex out of bounds. Enter valid value");
                    continue;
                }
                repeatVertex = false;
            }

            repeatVertex = true;
            while(repeatVertex){
                System.out.print("Enter vertex [2]: ");
                vertex2 = sc.nextInt();
                if(vertex2 < 1 || vertex2 > vertices){
                    System.out.println("Vertex out of bounds. Enter valid value");
                    continue;
                }
                repeatVertex = false;
            }

            System.out.print("Enter edge weight: ");
            int edgeWeight = sc.nextInt();

            // organizing vertices in order
            if(vertex1 < vertex2)
                combinedVertex = String.valueOf(vertex1).concat(String.valueOf(vertex2));
            else
                combinedVertex = String.valueOf(vertex2).concat(String.valueOf(vertex1));

            if(weightedEdges.containsKey(combinedVertex)){
                System.out.println("This edge already exists");
                continue;
            }

            weightedEdges.put(combinedVertex, edgeWeight);

            // repeat prompt
            System.out.print("Continue?: ");
            if(sc.next().equalsIgnoreCase("Y"))
                repeatInput = true;
            else
                repeatInput = false;

            ClearScreen.clearScreen();
            index++;
        } while(repeatInput || index > vertices + 1);

        // debug
        ClearScreen.clearScreen();
        System.out.println("Linked hashmap values:");
        System.out.println(weightedEdges);
    }

    private void kruskalAlgo(){
    }
}
