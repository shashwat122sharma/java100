package com.solution.arrays;

public class CheckIsArraySorted {
    public static void main(String[] args){
        int[] arr = {1, 1, 3, 4, 5};
        boolean isSorted = true;
        for(int i=0; i<arr.length-2;i++){
            if(arr[i+1] < arr[i]){
                isSorted = false;
            }
        }
        System.out.println(isSorted);
    }
}
