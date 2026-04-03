import kruskalprim.KruskalAndPrim;

import java.util.Scanner;

public class Main{
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Testing");
//        SortingAlgoComparison sac = new SortingAlgoComparison();
//        sac.selectSortingAlgo();

        KruskalAndPrim kp = new KruskalAndPrim();
        kp.kruskalAndPrimAlgo(sc);


    }
}