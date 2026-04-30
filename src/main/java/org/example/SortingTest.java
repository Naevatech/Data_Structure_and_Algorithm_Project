package org.example;
import java.util.Arrays;
import java.util.Random;

public class SortingTest {
    public static void sortingTest(int[] arr) {
        // The sizes required for your "Small, Medium, Large" testing
        // int[] sizes = {1000, 5000, 10000};

        for (int size : arr) {
            System.out.println("\n--- TESTING SIZE: " + size + " ---");

            // 1. Generate Random Data
            int[] randomData = generateRandomArray(size);

            // 2. Generate Already Sorted Data
            int[] sortedData = Arrays.copyOf(randomData, randomData.length);
            Arrays.sort(sortedData);

            // 3. Run the tests
//            System.out.println("Random Dataset:");
//            InsertionSort.insertionSort(Arrays.copyOf(randomData, randomData.length));
//            BubbleSort.bubbleSort(Arrays.copyOf(randomData, randomData.length));
//            QuickSort.quickSort(Arrays.copyOf(randomData, randomData.length));

            //sorted Data algorithm details
            System.out.println("Already Sorted Dataset (Best Case):");
            InsertionSort.insertionSort(sortedData);
            BubbleSort.bubbleSort(sortedData);
            QuickSort.quickSort(sortedData);
        }
    }

    public static int[] generateRandomArray(int size) {
        Random rd = new Random();
        int[] arr = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = rd.nextInt(100000); // This generates a random numbers between 0 and 99,999
        }
        return arr;
    }
}
