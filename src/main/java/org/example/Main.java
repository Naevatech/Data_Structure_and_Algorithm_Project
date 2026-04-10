package org.example;

//import static org.example.BubbleSort.printArray2;
//import static org.example.InsertionSort.printArray;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Array used for testing
        int[] arr = { 12, 11, 13, 5, 6 };

        //Insertion sort operation
//        InsertionSort ob = new InsertionSort();
        //InsertionSort.insertionSort(arr);
        //printArray(arr);

        //Bubble Sort Operation
//        BubbleSort bs = new BubbleSort();
        //BubbleSort.bubbleSort(arr);
        //printArray2(arr);

        //Quick SORT Operation
//        QuickSort qs = new QuickSort();
        //QuickSort.quickSort(arr);


        //Implementing the data required for our "Small, Medium, Large" dataset testing generated randomly
        int[] sizes = {1000, 5000, 10000};
        SortingTest.sortingTest(sizes);

    }
}