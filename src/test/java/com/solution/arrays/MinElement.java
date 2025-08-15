package com.solution.arrays;

public class MinElement {
    public static void main(String[] args){
        int[] arr = {3, 7, 2, 9, 4};
        int min = arr[0];
        for( int n: arr){
            if (n < min){
                min = n;
            }
        }
        System.out.println(min);
    }
}
