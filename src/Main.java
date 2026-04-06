import kruskalprim.KruskalAndPrim;
import recursivefunctions.InputRecursiveChoice;
import sortingalgo.SortingAlgoComparison;

import java.util.Scanner;

public class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.print("[1] Sorting Algorithm Comparisons\n" +
                "[2] Simulation of Kruskal's and Prim's\n" +
                "[3] Simulation of Recursive Functions\n" +
                "Choice: ");
        choice = sc.nextInt();

        switch (choice){
            case 1:
                System.out.println("You have selected the Sorting Algorithm Comparison.");
                SortingAlgoComparison sac = new SortingAlgoComparison();
                sac.selectSortingAlgo();
                break;
            case 2:
                System.out.println("You have selected Simulation of Kruskal's and Prim's.");
                KruskalAndPrim kp = new KruskalAndPrim();
                kp.kruskalAndPrimAlgo(sc);
                break;
            case 3:
                System.out.println("You have selected Simulation of Recursive Functions.");
                InputRecursiveChoice rc = new InputRecursiveChoice();
                rc.inputRecursiveFunctionChoice(sc);
                break;
            default:
                System.out.println("Invalid choice. Please select a valid option.");
        }
    }
}
