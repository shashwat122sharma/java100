package com.solution.arrays;

public class SecondSmallestElement {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5,6,7,8,9};
        int smallest = arr[0];
        int secondSmallest = arr[1];
        for (int n : arr){
            if(n < smallest){
                secondSmallest = smallest;
                smallest = n;
            } else if (n < secondSmallest) {
                secondSmallest = n;
            }
        }
        System.out.println(secondSmallest);
    }
}
