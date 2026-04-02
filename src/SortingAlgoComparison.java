import utility.InputValidation;
import utility.Stopwatch;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class SortingAlgoComparison {
    Scanner sc = new Scanner(System.in);
    Stopwatch sw = new Stopwatch();

    void selectSortingAlgo (){
        String choice = null;
        boolean isValid = false;

        do{
            System.out.println("You have picked sorting algorithm");
            System.out.println("Select whether arrays are: ");
            System.out.println("1. User Input");
            System.out.println("2. Randomized");
            System.out.println("Enter your choice (1-2): ");

            isValid = InputValidation.numberInputValidation(choice = sc.nextLine());
            if( isValid && (Integer.parseInt(choice) < 1 || Integer.parseInt(choice) > 2)){
                System.out.println("Invalid choice. Please select a valid choice.");
                isValid = false;
            }
        }while(!isValid);
        System.out.println();

        int datasetSize = inputDatasetSize();

        switch (Integer.parseInt(choice)){
            case 1:
                int[] arrayManual = new int[datasetSize];
                for(int i = 0; i < datasetSize; i++){
                    System.out.print("Enter element at index " + i + ": ");
                    arrayManual[i] = sc.nextInt();
                }
                processSortingAlgorithms(arrayManual, sw);
                break;

            case 2:
                int[] arrayRand = populateRandArray(datasetSize);
                processSortingAlgorithms(arrayRand, sw);
                break;

            default:
                System.out.println("Invalid input");
        }

        // testing code
//        switch (Integer.parseInt(choice)){
//            case 1:
//                // create rand array
//                System.out.println("You have selected Quick Sort");
//                int[] quickSortArray = populateRandArray();
//                System.out.println("Unsorted Array: " + Arrays.toString(quickSortArray));
//
//                // start process with timer
//                sw.startStopwatch();
//                quickSort(quickSortArray, 0, quickSortArray.length - 1);
//                sw.stopStopwatch();
//
//                // print results
//                System.out.println("Sorted Array: " + Arrays.toString(quickSortArray));
//                System.out.println("Time Taken in ms: " + sw.getElapsedTimeMillis());
//                break;
//            case 2:
//                System.out.println("You have selected Merge Sort");
//                int[] mergeSortArray = populateRandArray();
//                System.out.println("Unsorted Array: " + Arrays.toString(mergeSortArray));
//
//                // start process with timer
//                sw.startStopwatch();
//                mergeSort(mergeSortArray);
//                sw.stopStopwatch();
//
//                // print results
//                System.out.println("Sorted Array: " + Arrays.toString(mergeSortArray));
//                System.out.println("Time Taken in ms: " + sw.getElapsedTimeMillis());
//                break;
//            case 3:
//                System.out.println("You have selected Bubble Sort");
//                int[] bubbleSortArray= populateRandArray();
//                System.out.println("Unsorted Array: " + Arrays.toString(bubbleSortArray));
//
//                sw.startStopwatch();
//                bubbleSort(bubbleSortArray);
//                sw.stopStopwatch();
//
//                System.out.println("Sorted Array: " + Arrays.toString(bubbleSortArray));
//                System.out.println("Time Taken in ms: " + sw.getElapsedTimeMillis());
//                break;
//            default:
//                System.out.println("Invalid choice. Please select a valid sorting algorithm.");
//        }
    }

    private void processSortingAlgorithms(int[] array, Stopwatch sw){
        long quickSortET, mergeSortEt, bubbleSortET;


        // process
        int[] quickSortArray = Arrays.copyOf(array, array.length);
        sw.startStopwatch();
        quickSort(quickSortArray, 0, quickSortArray.length - 1);
        sw.stopStopwatch();
        quickSortET = sw.getElapsedTimeMillis();

        int[] mergeSortArray= Arrays.copyOf(array, array.length);
        sw.startStopwatch();
        mergeSort(mergeSortArray);
        sw.stopStopwatch();
        mergeSortEt = sw.getElapsedTimeMillis();

        int[] bubbleSortArray= Arrays.copyOf(array, array.length);
        sw.startStopwatch();
        bubbleSort(bubbleSortArray);
        sw.stopStopwatch();
        bubbleSortET = sw.getElapsedTimeMillis();


        // output
        System.out.printf("%n%-15s | %-10s%n", "Sorting Algorithm", "Sorted output");
        System.out.println("===================================");
        System.out.printf("%-17s | %-10s%n", "Quick Sort", Arrays.toString(quickSortArray));
        System.out.printf("%-17s | %-10s%n", "Merge Sort", Arrays.toString(mergeSortArray));
        System.out.printf("%-17s | %-10s%n", "Bubble Sort", Arrays.toString(bubbleSortArray));

        System.out.printf("%n%-15s | %-10s%n", "Sorting Algorithm", "Elapsed Time in ms");
        System.out.println("===================================");
        System.out.printf("%-17s | %-10d%n", "Quick Sort", quickSortET);
        System.out.printf("%-17s | %-10d%n", "Merge Sort", mergeSortEt);
        System.out.printf("%-17s | %-10d%n", "Bubble Sort", bubbleSortET);
    }














    private void quickSort (int[] quickSortArray, int startIndex, int endIndex){
        // base case
        if (endIndex <= startIndex)
            return;

        int pivot = partition(quickSortArray, startIndex, endIndex);
        // recursion case
        quickSort(quickSortArray, startIndex, pivot - 1); // left partition
        quickSort(quickSortArray, pivot + 1, endIndex); // right partition
    }

    private int partition(int[] quickSortArray, int startIndex, int endIndex){
        int pivotValue = quickSortArray[endIndex]; // set at end to make sure to achieve avg time complexity
        int i = startIndex - 1;

        // swap logic
        for(int j = startIndex; j <= endIndex; j++){
            if(quickSortArray[j] < pivotValue){
                i++;
                int temp = quickSortArray[i];
                quickSortArray[i] = quickSortArray[j];
                quickSortArray[j] = temp;
            }
        }

        // put pivot value in correct position
        i++;
        int temp = quickSortArray[i];
        quickSortArray[i] = quickSortArray[endIndex];
        quickSortArray[endIndex] = temp;

        // System.out.println("Process: " + Arrays.toString(quickSortArray));
        return i;
    }














    void mergeSort(int[] array){
        int length = array.length;

        // base case
        if(length <= 1)
            return;

        // create subArrays
        int middleIndex = length / 2;
        int[] leftArray = new int[middleIndex];
        int[] rightArray = new int[length - middleIndex];

        // copy values from original array to subarray
        int i = 0;
        int j = 0;
        for(i = 0; i < length; i++){
            if(i < middleIndex)
                leftArray[i] = array[i];
            else{
                rightArray[j] = array[i];
                j++;
            }
        }

        // recursion case
        mergeSort(leftArray);
        mergeSort(rightArray);
        merge(array, leftArray, rightArray);
    }
    void merge(int[] ogArray, int[] leftArray, int[] rightArray){
        int leftSize = ogArray.length / 2;
        int rightSize = ogArray.length - leftSize;
        int i = 0, li = 0, ri = 0;

        // process
        while (li < leftSize && ri < rightSize){
            if(leftArray[li] < rightArray[ri]){
                ogArray[i] =  leftArray[li];
                i++;
                li++;
            }else{
                ogArray[i] = rightArray[ri];
                i++;
                ri++;
            }
        }

        // in case of leftover elements (uncheckable since can't compare)
        while(li < leftSize){
            ogArray[i] =  leftArray[li];
            i++;
            li++;
        }
        while(ri < rightSize){
            ogArray[i] = rightArray[ri];
            i++;
            ri++;
        }
    }









    void bubbleSort(int[] bubbleSortArray){
        int length = bubbleSortArray.length;
        int sortedLength = length;

        for(int i = 0; i < length; i++){
            for(int j = 1; j < sortedLength; j++){
                if(bubbleSortArray[j] < bubbleSortArray[j-1]){
                    int temp = bubbleSortArray[j - 1];
                    bubbleSortArray[j - 1] = bubbleSortArray [j];
                    bubbleSortArray[j] = temp;
                }
            }
            sortedLength--;
        }
    }

    int inputDatasetSize(){
        String datasetSize = null;
        System.out.print("Enter datasetSize: ");
        boolean isValid = InputValidation.numberInputValidation(datasetSize = sc.nextLine());

        if(isValid)
            return Integer.parseInt(datasetSize);

        return 0;
    }

    int[] populateRandArray(int datasetSize){

        // populate array
        Random rand = new Random();
        int minBound = 1; // feel free to change value
        int maxBound = datasetSize*2; // feel free to change value
        return rand.ints(minBound, maxBound).distinct().limit(datasetSize).toArray();
    }

}
