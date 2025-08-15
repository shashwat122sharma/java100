package com.solution.arrays;

public class ReverseArray {
    public static void main(String[] args){
        int[] arr = {1,2,3,4,5};
        for (int i=0 , j=arr.length-1; i<j; i++,j-- ){
            arr[i] = arr[i] + arr[j];
            arr[j] = arr[i] - arr[j];
            arr[i] = arr[i] - arr[j];
        }
        for(int n:arr) {
            System.out.print(n + " ");
        }
    }
}
