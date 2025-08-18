package com.solution.arrays;

public class SecondLargestElement {
    public static void main(String[] args){
        int[] arr = {5, 3, 7, 2, 9, 4, 8};
        int largest = 0;
        int secondLargest = 0;
        for( int n: arr){
            if (n > largest){
                secondLargest = largest;
                largest = n;
            } else if (n > secondLargest) {
                secondLargest = n;
            }
        }
        System.out.println(secondLargest);
    }
}
