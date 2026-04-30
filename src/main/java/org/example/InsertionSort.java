package org.example;

public class InsertionSort {

    public static void insertionSort(int[] data) {
        int in, out, temp;
        int swapIS = 0;
        int comparisonsIS = 0;
        int copiesIS = 0;

        // Start the timer
        long start = System.nanoTime();

        for (out = 1; out < data.length; out++) {
            temp = data[out];
            copiesIS++;

            // The comparison happens in the condition of the for loop
            for (in = out; in > 0; in--) {
                comparisonsIS++; // Increment for each check
                if (data[in - 1] >= temp) {
                    data[in] = data[in - 1];
                    swapIS++;
                } else {
                    // If the condition is false, the loop breaks,
                    // but the comparison still happened.
                    break;
                }
            }
            data[in] = temp;
        }

        // Stop the timer
        long end = System.nanoTime();
        long duration = end - start;
        // Print results matching required format
        System.out.println("\n-----Insertion Sort-----");
        System.out.println("Insertion sort: swapsIS=" + swapIS);
        System.out.println("Insertion sort: ComparisonsIS=" + comparisonsIS);
        System.out.println("Insertion sort: CopiesIS=" + copiesIS);
        System.out.println("Insertion sort Execution time (ns): " + duration);
        // Conversion to milliseconds for easier graphing in Excel
        System.out.println("Insertion sort Execution time (milliseconds): " + (duration / 1_000_000.0));
    }

    /* A utility function to print array of size n */
//    public static void printArray(int[] data) {
//        int n = data.length;
//        for (int i = 0; i < n; ++i)
//            System.out.print(data[i] + " ");
//        System.out.println();
//    }
}