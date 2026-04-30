package org.example;

public class QuickSort {

    // We use class-level variables to track stats across all recursive calls
    private static int swapQS = 0;
    private static int comparisonQS = 0;

    // The Partition function (Logic kept the same)
    private static int partition(int[] arr, int begin, int end) {
        int pivot = arr[end];
        int i = (begin - 1);

        for (int j = begin; j < end; j++) {
            comparisonQS++; // Every time we check 'if (arr[j] <= pivot)'
            if (arr[j] <= pivot) {
                i++;
                int swapTemp = arr[i];
                arr[i] = arr[j];
                arr[j] = swapTemp;
                swapQS++; // Increment swap count
            }
        }

        int swapTemp = arr[i + 1];
        arr[i + 1] = arr[end];
        arr[end] = swapTemp;
        swapQS++; // Final swap for the pivot

        return i + 1;
    }

    // The Recursive function (Logic kept the same)
    private static void sortRecursive(int[] arr, int begin, int end) {
        if (begin < end) {
            int partitionIndex = partition(arr, begin, end);
            sortRecursive(arr, begin, partitionIndex - 1);
            sortRecursive(arr, partitionIndex + 1, end);
        }
    }

    // NEW: Public Wrapper Method for Performance Testing
    // This allows you to call QuickSort.quickSort(arr) just like BubbleSort
    public static void quickSort(int[] arr) {
        // Reset counters for each new full sort
        swapQS = 0;
        comparisonQS = 0;

        long start = System.nanoTime();

        // Call the actual recursive logic
        sortRecursive(arr, 0, arr.length - 1);

        long end = System.nanoTime();
        long duration = end - start;
        // Output results exactly as you did for BubbleSort
        System.out.println("\n-----Quick Sort-----");
        System.out.println("SwapsQS=" + swapQS);
        System.out.println("ComparisonsQS= " + comparisonQS);
        System.out.println("Execution time (ns): " + duration);
        // Conversion to milliseconds for easier graphing in Excel
        System.out.println("Execution time (milliseconds): " + (duration / 1_000_000.0));
    }
}