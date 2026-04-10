package org.example;

public class BubbleSort {
    public static void bubbleSort(int[] data) {
        int swapBS = 0, comparisonBS = 0;

        // 1. Capture start time immediately before the sorting logic
        long start = System.nanoTime();

        for (int out = data.length - 1; out > 0; out--) {
            for (int in = 0; in < out; in++) {
                comparisonBS++;
                if (data[in] > data[in + 1]) {
                    int tmp = data[in];
                    data[in] = data[in + 1];
                    data[in + 1] = tmp;
                    swapBS++;
                }
            }
            // REMOVED: Printing the array here.
            // Only print during small-scale debugging, not during performance testing!
        }

        // 2. Capture end time immediately after the sorting logic finishes
        long end = System.nanoTime();
        long duration = end - start;

        System.out.println("\n-----Bubble Sort-----");
        System.out.println("Bubble sort swapsBS=" + swapBS);
        System.out.println("Bubble sort ComparisonsBS= " + comparisonBS);
        System.out.println("Bubble sort Execution time (nanoseconds): " + duration);

        // 3. Optional: Convert to milliseconds for easier graphing in Excel
        System.out.println("Bubble sort Execution time (milliseconds): " + (duration / 1_000_000.0));
    }

//    static void printArray2(int[] data)
//    {
//        int n = data.length;
//        for (int datum : data) System.out.print(datum + " ");
//
//        System.out.println();
//    }
}
