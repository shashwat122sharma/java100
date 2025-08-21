package com.solution.arrays;

public class MoveAllZerosToEnd {
    public static void main(String[] args){
        int[] arr = {0, 1, 0, 3, 12};
        int count =0;
        for (int n: arr){
            if (n == 0){
                count ++;
            }
        }
        int temp;
        for (int i =0; i< (arr.length-count); i++){
            if (arr[i] ==0){
                i++;
                arr[i-1]= arr[i];
            }else {
                arr[i-count] = arr[i];
            }
        }

    }
}
